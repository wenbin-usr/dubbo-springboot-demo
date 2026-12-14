package edu.whpu.mcp.service.impl;

import edu.whpu.mcp.service.HelloService;
import edu.whpu.mcp.service.model.ComplexRequest;
import edu.whpu.mcp.service.model.ComplexResponse;
import org.apache.dubbo.config.annotation.DubboService;

/**
 * 服务实现：必须设置 mcpEnabled = true，否则该服务不会被注册为 MCP 工具。
 */
@DubboService(mcpEnabled = true)
public class HelloServiceImpl implements HelloService {

    @Override
    public String sayHello(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Hello, guest!";
        }
        return "Hello, " + name + "!";
    }

    @Override
    public ComplexResponse greetComplex(ComplexRequest request) {
        if (request == null) {
            return new ComplexResponse("Error: request is null", false, 400);
        }
        String message = "Greeting: " + request.getGreeting()
                + ", Count: " + request.getCount()
                + ", Active: " + request.isActive()
                + ", Detail: " + request.getNestedDetail()
                + ", Tags: " + request.getTags();
        return new ComplexResponse(message, true, 200);
    }
}
