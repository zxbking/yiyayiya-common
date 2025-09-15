package com.yiya.code.enums;

/**
 * 异常枚举
 *
 * @author zhangxb
 * @date 2022/11/14
 */
public interface ApiStatusEnum extends BaseEnum<Integer, String> {
    String getStatusCode();
}
