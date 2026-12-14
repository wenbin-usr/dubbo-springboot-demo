package edu.whpu.mcp.service.model;

import java.io.Serializable;
import java.util.List;

/**
 * 复杂请求对象，用于演示 MCP 工具如何描述嵌套 POJO 参数。
 */
public class ComplexRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    private String greeting;
    private int count;
    private boolean active;
    private String nestedDetail;
    private List<String> tags;

    public String getGreeting() {
        return greeting;
    }

    public void setGreeting(String greeting) {
        this.greeting = greeting;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getNestedDetail() {
        return nestedDetail;
    }

    public void setNestedDetail(String nestedDetail) {
        this.nestedDetail = nestedDetail;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    @Override
    public String toString() {
        return "ComplexRequest{greeting='" + greeting + "', count=" + count
                + ", active=" + active + ", nestedDetail='" + nestedDetail
                + "', tags=" + tags + "}";
    }
}
