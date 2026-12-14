package edu.whpu.mcp.service;

import edu.whpu.mcp.service.model.ComplexRequest;
import edu.whpu.mcp.service.model.ComplexResponse;
import org.apache.dubbo.mcp.annotations.McpTool;
import org.apache.dubbo.mcp.annotations.McpToolParam;
import org.apache.dubbo.remoting.http12.rest.Mapping;

/**
 * 示例服务接口：接口方法上加 @McpTool 即暴露为 MCP 工具。
 */
@Mapping("")
public interface HelloService {

    @McpTool(
            name = "sayHello",
            description = "向指定的人打招呼，返回一句问候语",
            tags = {"demo", "hello"})
    @Mapping("/hello")
    String sayHello(
            @McpToolParam(name = "name", description = "要打招呼的人名", required = true) String name);

    @McpTool(
            name = "greetComplex",
            description = "根据传入的复杂对象生成一段描述信息",
            tags = {"demo", "complex"})
    @Mapping("/greetComplex")
    ComplexResponse greetComplex(
            @McpToolParam(name = "request", description = "包含问候语、数量、开关等字段的请求对象", required = true)
                    ComplexRequest request);
}
