package com.yiya.code.annotation;

import java.lang.annotation.*;

import org.springframework.core.annotation.AliasFor;

import com.yiya.code.enums.ApiTypeEnum;
import com.yiya.code.enums.LogLevelEnums;

/**
 * 接口定义信息
 *
 * @author zhangxb
 * @date 2022/11/15
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Api {
    /**
     * 接口类型，查询类接口、导出类接口、操作类接口、新增类接口、删除类接口、更新类接口
     *
     * @return {String}
     */
    @AliasFor("apiType")
    ApiTypeEnum value() default ApiTypeEnum.QUERY;

    /**
     * 接口类型，查询类接口、导出类接口、操作类接口、新增类接口、删除类接口、更新类接口
     *
     * @return {String}
     */
    ApiTypeEnum apiType() default ApiTypeEnum.QUERY;

    /**
     * 接口版本
     * 
     * @return
     */
    String apiValue() default "";

    /**
     * 打印日志级别
     * 
     * @return
     */
    LogLevelEnums logLevel() default LogLevelEnums.DEBUG;

    /**
     * 是否开放接口
     * 
     * @return
     */
    boolean isOpenInterface() default false;
}
