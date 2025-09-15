package com.yiya.code.vaild;



import com.yiya.code.vaild.validator.DateStrFormatValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * 以字符串接收日期时，检验字符串是否符合日期格式
 *
 * @author zhangxb
 * @date 2021/11/12
 */
@Documented
@Constraint(validatedBy = {DateStrFormatValidator.class})
@Target({METHOD, FIELD, ANNOTATION_TYPE, CONSTRUCTOR, PARAMETER, TYPE_USE})
@Retention(RUNTIME)
public @interface DateStrFormat {

    String regex() default "yyyy-MM-dd HH:mm:ss";

    String message() default "{com.ihyht.cloud.common.core.vaild.DateStrFormat.message}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
