# Bug 修复记录：Dubbo Triple 协议下 Netty 版本冲突导致调用失败

## 现象

`product-service` 从 `dubbo` 协议切换为 `tri`（Triple）协议后，`order-service` 启动及调用时报错。

### 1. 启动时的 WARN/ERROR

```
WARN  .r.c.e.l.ServiceInstancesChangedListener : [DUBBO] Received address refresh retry event ...
ERROR o.a.d.r.client.metadata.MetadataUtils : [DUBBO] Failed to get app metadata for revision ...
  ... instance 10.32.90.17:50051, error code: 1-39

org.apache.dubbo.rpc.RpcException: Fail to invoke remote method: getMetadataInfo,
  provider: tri://10.32.90.17:50051/org.apache.dubbo.metadata.MetadataService...
Caused by: org.apache.dubbo.rpc.StatusRpcException: UNAVAILABLE : upstream 10.32.90.17:50051 is unavailable
  at org.apache.dubbo.rpc.protocol.tri.TripleInvoker.doInvoke(TripleInvoker.java:122)
```

### 2. 业务接口调用失败

访问 `http://127.0.0.1:7070/order/demo` 返回 HTTP 500：

```
org.apache.dubbo.rpc.RpcException: Failed to invoke the method getById ...
No provider available for the service edu.whpu.service.ProductService
```

### 3. 表面现象容易误导

- 本机 `netstat` 显示 `0.0.0.0:50051 LISTENING`，端口正常；
- `curl http://127.0.0.1:50051/` 和 `curl http://10.32.90.17:50051/` 都能建立 TCP 连接并返回 HTTP 404；
- 因此容易误判为防火墙、IP 绑定、Nacos 注册地址等问题，但实际都不是。

## 根因

**Spring Boot 2.4.0 依赖管理把 Netty 锁定在 `4.1.54.Final`，与 Dubbo 3.2.0 的 Triple 协议实现不兼容。**

开启 Netty / Triple 调试日志后，可以抓到真正的异常：

```
WARN  io.netty.channel.ChannelInitializer : Failed to initialize a channel. Closing: [id: 0x6e20eeb1]

java.lang.NoSuchMethodError: io.netty.handler.codec.http2.Http2FrameCodecBuilder: method <init>()V not found
    at org.apache.dubbo.rpc.protocol.tri.TripleHttp2FrameCodecBuilder.<init>(TripleHttp2FrameCodecBuilder.java:32)
    at org.apache.dubbo.rpc.protocol.tri.TripleHttp2FrameCodecBuilder.fromConnection(TripleHttp2FrameCodecBuilder.java:37)
    at org.apache.dubbo.rpc.protocol.tri.TripleHttp2FrameCodecBuilder.forClient(TripleHttp2FrameCodecBuilder.java:45)
    at org.apache.dubbo.rpc.protocol.tri.TripleHttp2Protocol.configClientPipeline(TripleHttp2Protocol.java:147)
    at org.apache.dubbo.remoting.transport.netty4.NettyConnectionClient$1.initChannel(NettyConnectionClient.java:129)
```

确认依赖版本：

```bash
mvn dependency:tree -Dincludes=io.netty
# io.netty:netty-all:jar:4.1.54.Final
# io.netty:netty-codec-http2:jar:4.1.54.Final
# ...
```

原因链路：

1. 根 `pom.xml` 继承 `spring-boot-starter-parent:2.4.0`，其 `spring-boot-dependencies` 通过 `netty.version` 属性统一管理所有 `io.netty:*` 依赖，版本为 `4.1.54.Final`；
2. 子模块直接引入了 `dubbo-rpc-triple:3.2.0`，Dubbo 自身没有强制指定更高版本的 Netty 4，项目实际解析到的是 Spring Boot 管理的 `4.1.54.Final`；
3. Dubbo 3.2.0 的 `TripleHttp2FrameCodecBuilder` 继承 `io.netty.handler.codec.http2.Http2FrameCodecBuilder` 并调用无参构造 `super()`，该无参构造在 `4.1.54.Final` 中不存在（新版 Netty 才提供），运行时抛出 `NoSuchMethodError`；
4. 异常发生在 Netty Channel 初始化阶段，Channel 被立即关闭。消费端看到的是连接被关闭/不可用，于是 `TripleInvoker` 将其包装成 `UNAVAILABLE : upstream ... is unavailable`；服务端侧通道初始化同样会失败，表现为请求超时（`DEADLINE_EXCEEDED`）。

## 底层原理

### 1. Triple 协议的 Channel 初始化流程

Dubbo Triple 协议基于 HTTP/2 实现，客户端建立 TCP 连接后，在 `channelActive` 之前通过 `ChannelInitializer.initChannel` 装配 pipeline：

```
NettyConnectionClient.initChannel()
  -> TripleHttp2Protocol.configClientPipeline()
      -> TripleHttp2FrameCodecBuilder.forClient()   // 继承 Netty Http2FrameCodecBuilder
          -> Http2FrameCodecBuilder.<init>()        // Netty 4.1.54 中不存在此无参构造
```

`TripleHttp2FrameCodecBuilder` 是 Dubbo 对 Netty HTTP/2 帧编解码器的扩展（用于定制 flow controller、settings 等）。它依赖新版 Netty 的构造签名，一旦运行时实际加载的是旧版 Netty，就会在链接阶段报 `NoSuchMethodError`。由于这个错误发生在 Channel 初始化的异步回调里，业务线程通常只能感知到连接失败/超时，错误信息不具有指向性。

### 2. 为什么错误信息是 UNAVAILABLE / DEADLINE_EXCEEDED

- `NoSuchMethodError` 抛出后，`ChannelInitializer` 捕获并关闭 Channel；
- 客户端的 `ClientStream` 收不到任何 HTTP/2 响应帧，连接关闭事件被 `TripleInvoker` 转换为 gRPC 状态码 `UNAVAILABLE`；
- 如果连接已建立但服务端处理链初始化失败，客户端则会等到超时并报 `DEADLINE_EXCEEDED`；
- 启动阶段 `ServiceInstancesChangedListener` 需要通过 Triple 调用 provider 的 `MetadataService.getMetadataInfo`，因此尚未发起业务调用就先出现大量 `UNAVAILABLE` 重试日志。

### 3. Spring Boot 与 Dubbo 的依赖管理冲突

`spring-boot-starter-parent` 通过 `dependencyManagement` 锁定第三方依赖版本，优先级高于传递依赖声明的版本。子 POM 中 `dubbo-rpc-triple:3.2.0` 传递引入的 Netty 版本会被 Spring Boot 管理版本覆盖。因此即使 Dubbo 与 Netty 各自单独看都"正常"，组合在一起也可能出现二进制不兼容。

## 修复步骤

### 1. 在根 `pom.xml` 覆盖 Netty 版本

```xml
<properties>
  <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
  <netty.version>4.1.100.Final</netty.version>
</properties>
```

Spring Boot 的 `spring-boot-dependencies` 中所有 Netty 依赖版本都引用 `${netty.version}`，在子 POM 中重定义该属性即可统一升级。

### 2. 刷新 Maven 并确认版本

IDEA 中执行 **Reload All Maven Projects**，或命令行确认：

```bash
mvn dependency:tree -Dincludes=io.netty
```

输出中应全部为 `4.1.100.Final`。

### 3. 重启服务

- 先重启 `product-service`（服务端 Netty 也需要新版本）；
- 再重启 `order-service`。

### 4. 验证

```bash
curl http://127.0.0.1:7070/order/demo
```

返回商品 JSON（如 `{"id":123,"name":"苹果14手机","price":6899.0}`）即表示 Triple 调用正常。

如果使用 fat jar 部署，需在修改 POM 后重新打包：

```bash
mvn -DskipTests package -pl order-service,product-service -am
```

## 排查经验

1. **端口通不等于协议正常**：TCP 能连上、HTTP/1.1 能返回响应，只能说明服务在监听；协议层（HTTP/2 帧初始化）的 `NoSuchMethodError` 不会出现在普通连接检查中。
2. **优先看完整堆栈的第一现场**：`UNAVAILABLE`、`DEADLINE_EXCEEDED` 只是结果包装，真正异常要打开 `io.netty`、`org.apache.dubbo.rpc.protocol.tri` 的 DEBUG 日志定位。
3. **Spring Boot 2.4.x + Dubbo 3.2 Triple 必须升级 Netty**：这是已知的依赖管理冲突组合，涉及 Triple / gRPC 等基于 HTTP/2 的能力时务必检查 `mvn dependency:tree -Dincludes=io.netty`。
