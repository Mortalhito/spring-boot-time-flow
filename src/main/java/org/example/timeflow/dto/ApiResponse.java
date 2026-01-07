package org.example.timeflow.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 统一接口返回包装类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    /**
     * 业务状态码
     * 0     = 成功
     * 非 0  = 失败
     */
    private int code;

    /**
     * 提示信息（成功 / 错误描述）
     */
    private String message;

    /**
     * 实际返回数据
     */
    private T data;

    /* ================== 成功 ================== */

    /** 成功（无数据） */
    public static <T> ApiResponse<T> success() {
        return new ApiResponse<>(0, "ok", null);
    }

    /** 成功（有数据） */
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(0, "ok", data);
    }

    /** 成功（自定义提示） */
    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(0, message, data);
    }

    /* ================== 失败 ================== */

    /** 失败（通用） */
    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(-1, message, null);
    }

    /** 失败（自定义错误码） */
    public static <T> ApiResponse<T> error(int code, String message) {
        return new ApiResponse<>(code, message, null);
    }
}
