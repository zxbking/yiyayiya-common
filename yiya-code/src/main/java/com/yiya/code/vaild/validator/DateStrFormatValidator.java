package com.yiya.code.vaild.validator;

import com.yiya.code.vaild.DateStrFormat;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.apache.commons.lang3.StringUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;

/**
 * @author zhangxb
 * @date 2021/11/12
 */
public class DateStrFormatValidator implements ConstraintValidator<DateStrFormat, String> {
    private DateStrFormat annotation;

    @Override
    public void initialize(DateStrFormat annotation) {
        this.annotation = annotation;
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (StringUtils.isBlank(value)) {
            return true;
        }
        if (StringUtils.isBlank(annotation.regex())) {
            return false;
        }
        SimpleDateFormat dateFormat = new SimpleDateFormat(annotation.regex());
        try {
            dateFormat.parse(value);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }
}
