package edu.whpu.mcp;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Dubbo MCP 示例程序启动类。
 *
 * <p>启动后访问 MCP 端点（默认 streamable）：
 * <pre>
 *   POST http://127.0.0.1:50055/mcp/streamable/message
 * </pre>
 */
@SpringBootApplication
@EnableDubbo
public class McpDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(McpDemoApplication.class, args);
    }
}
