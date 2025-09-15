package com.yiya.code.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 权限管控类型
 *
 * @author zhangxb
 * @date 2022/11/13
 */

@Getter
@AllArgsConstructor
public enum TokenTypeEnum implements BaseEnum<String, String> {
    /**
     * REDIS
     */
    REDIS("REDIS", "REDIS"),
    /**
     * JWT
     */
    JWT("JWT", "JWT");

    private String code;
    private String text;
}
