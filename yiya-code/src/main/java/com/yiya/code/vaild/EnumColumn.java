package com.yiya.code.vaild;


import com.yiya.code.enums.BaseEnum;
import com.yiya.code.vaild.validator.EnumColumnValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.io.Serializable;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * 枚举字段校验 继承BaseEnum的枚举类，根据字段进行校验 该枚举类添加@FieldNameConstants注解
 *
 * @author zhangxb
 * @date 2021/11/12
 */
@Documented
@Constraint(validatedBy = {EnumColumnValidator.class})
@Target({METHOD, FIELD, ANNOTATION_TYPE, CONSTRUCTOR, PARAMETER, TYPE_USE})
@Retention(RUNTIME)
public @interface EnumColumn {

    Class<? extends BaseEnum<? extends Serializable, ? extends Serializable>> enumClass();

    String column() default "";

    String message() default "{com.ihyht.cloud.common.core.vaild.EnumColumn.message}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
