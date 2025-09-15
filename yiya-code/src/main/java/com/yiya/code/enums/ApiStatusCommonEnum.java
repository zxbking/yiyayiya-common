package com.yiya.code.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 类用途
 *
 * @author zhangxb
 * @date 2022/11/14
 */
@Getter
@AllArgsConstructor
public enum ApiStatusCommonEnum implements ApiStatusEnum {
    /**
     * 请求成功
     */
    OK(1, "OK", "请求成功"),
    /**
     * 系统错误
     */
    SYSTEM_ERROR(5000, "SYSTEM_ERROR", "系统错误"),
    /**
     * 数据库异常
     */
    DAO_EXCEPTION(5001, "DAO_EXCEPTION", "数据库异常"),
    /**
     * 权限拒绝访问
     */
    PERMISSION_DENY(5002, "PERMISSION_DENY", "权限拒绝访问"),
    /**
     * 无权操作
     */
    FORBIDDEN_ACTION(5003, "FORBIDDEN_ACTION", "无权操作"),
    /**
     * 账户不存在
     */
    ACCOUNT_NOT_EXISTS(5004, "ACCOUNT_NOT_EXISTS", "账户不存在"),
    /**
     * 账户异常
     */
    ACCOUNT_ABNORMAL(5005, "ACCOUNT_ABNORMAL", "账户异常"),
    /**
     * 参数非法
     */
    ILLEGAL_ARGUMENT(5006, "ILLEGAL_ARGUMENT", "参数非法"),
    /**
     * 参数格式不正确
     */
    INVALID_PARAMETERS(5007, "INVALID_PARAMETERS", "参数格式不正确"),
    /**
     * 批量操作部分失败
     */
    PARTIAL_FAILURE(5008, "PARTIAL_FAILURE", "批量操作部分失败");

    /**
     * API接口代码
     */
    private Integer code;
    /**
     * API接口代码
     */
    private String statusCode;
    /**
     * 代码描述
     */
    private String text;
}
