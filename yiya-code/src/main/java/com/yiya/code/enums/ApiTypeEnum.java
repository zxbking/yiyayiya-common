package com.yiya.code.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 接口类型，查询类接口、导出类接口、操作类接口、新增类接口、删除类接口、更新类接口
 *
 * @author zhangxb
 * @date 2022/11/13
 */

@Getter
@AllArgsConstructor
public enum ApiTypeEnum implements BaseEnum<String, String> {
    /**
     * 查询类接口
     */
    QUERY("QUERY", "查询类接口"),
    /**
     * 导出类接口
     */
    EXPORT("EXPORT", "导出类接口"),
    /**
     * 导入类接口
     */
    IMPORT("EXPORT", "导出类接口"),
    /**
     * 操作类接口
     */
    OPERATE("OPERATE", "操作类接口"),
    /**
     * 新增类接口
     */
    ADD("ADD", "新增类接口"),
    /**
     * 删除类接口
     */
    DELETE("DELETE", "删除类接口"),
    /**
     * 更新类接口
     */
    UPDATE("UPDATE", "更新类接口");

    private String code;
    private String text;

    /**
     * 是否需要进行安全等级过滤
     * 
     * @param apiTypeEnum
     * @return
     */
    public static boolean isVailDataScope(ApiTypeEnum apiTypeEnum) {
        return QUERY.getCode().equals(apiTypeEnum.getCode());
    }
}
