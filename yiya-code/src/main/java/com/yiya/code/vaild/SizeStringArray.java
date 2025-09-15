package com.yiya.code.vaild;



import com.yiya.code.vaild.validator.StringArrayLengthValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * 字符串数组长度校验 以某个分割符来切分得到的数组的长度校验
 *
 * @author zhangxb
 * @date 2021/11/12
 */
@Documented
@Constraint(validatedBy = {StringArrayLengthValidator.class})
@Target({METHOD, FIELD, ANNOTATION_TYPE, CONSTRUCTOR, PARAMETER, TYPE_USE})
@Retention(RUNTIME)
public @interface SizeStringArray {

    int min() default 0;

    int max() default Integer.MAX_VALUE;

    String regex() default " ";

    String message() default "{com.ihyht.cloud.common.core.vaild.SizeStringArray.message}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
