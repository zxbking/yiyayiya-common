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
public enum PermissionTypeEnum implements BaseEnum<String, String> {
    /**
     * 所有权限
     */
    FULL_ACCESS("FULL_ACCESS", "所有权限"),
    /**
     * 限制权限
     */
    LIMIT_PERMISSIONS("LIMIT_PERMISSIONS", "限制权限"),
    /**
     * 没有权限
     */
    NO_ACCESS("NO_ACCESS", "没有权限");

    private String code;
    private String text;
}
