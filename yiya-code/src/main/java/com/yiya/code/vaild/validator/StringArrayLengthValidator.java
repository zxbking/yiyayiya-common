package com.yiya.code.vaild.validator;

import com.yiya.code.vaild.SizeStringArray;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.apache.commons.lang3.StringUtils;


/**
 * @author zhangxb
 * @date 2021/11/12
 */
public class StringArrayLengthValidator implements ConstraintValidator<SizeStringArray, String> {

    private SizeStringArray annotation;

    @Override
    public void initialize(SizeStringArray annotation) {
        this.annotation = annotation;
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (StringUtils.isBlank(value)) {
            return true;
        }
        String[] arr = value.split(annotation.regex());
        return arr.length >= annotation.min() && arr.length <= annotation.max();
    }
}
