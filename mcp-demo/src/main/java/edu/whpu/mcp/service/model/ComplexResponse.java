package edu.whpu.mcp.service.model;

import java.io.Serializable;

/**
 * 复杂响应对象。注意 MCP 调用结果目前取 toString()，不会结构化展开字段。
 */
public class ComplexResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    private String message;
    private boolean success;
    private int code;

    public ComplexResponse() {}

    public ComplexResponse(String message, boolean success, int code) {
        this.message = message;
        this.success = success;
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    @Override
    public String toString() {
        return "ComplexResponse{message='" + message + "', success=" + success + ", code=" + code + "}";
    }
}
