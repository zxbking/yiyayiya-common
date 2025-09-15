package com.yiya.code.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author zhangxb
 * @date 2021/12/9
 */
public interface CommonEnum {
    @Getter
    @AllArgsConstructor
    enum UseState implements BaseEnum<Integer, String> {
        /**
         * 启用
         */
        ENABLE(1, "启用"),
        /**
         * 禁用
         */
        DISABLE(0, "禁用");

        private Integer code;
        private String text;
    }

    @Getter
    @AllArgsConstructor
    enum DelState implements BaseEnum<Integer, String> {
        /**
         * 已刪除
         */
        DISABLE(1, "已刪除"),
        /**
         * 未删除
         */
        ENABLE(0, "未删除");

        private Integer code;
        private String text;
    }

}
