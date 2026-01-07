package org.example.timeflow.dto;


public enum ErrorCode {

    SUCCESS(0, "ok"),

    // 通用错误
    PARAM_ERROR(40001, "参数错误"),
    UNAUTHORIZED(40101, "未登录或登录已过期"),
    FORBIDDEN(40301, "无权限"),
    NOT_FOUND(40401, "资源不存在"),

    // 业务错误
    EMAIL_CODE_ERROR(50001, "验证码错误或已过期"),
    EMAIL_ALREADY_REGISTERED(50002, "邮箱已被注册"),
    USERNAME_EXISTS(50003, "用户名已存在");

    public final int code;
    public final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
