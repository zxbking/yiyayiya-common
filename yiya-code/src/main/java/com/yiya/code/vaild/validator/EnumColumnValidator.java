package com.yiya.code.vaild.validator;


import com.yiya.code.enums.BaseEnum;
import com.yiya.code.vaild.EnumColumn;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.io.Serializable;

/**
 * @author zhangxb
 * @date 2021/11/12
 */
public class EnumColumnValidator implements ConstraintValidator<EnumColumn, Serializable> {
    private EnumColumn annotation;

    @Override
    public void initialize(EnumColumn annotation) {
        this.annotation = annotation;
    }

    @Override
    public boolean isValid(Serializable value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }
        return BaseEnum.getByColunm(annotation.enumClass(), annotation.column(), value) != null;
    }
}
