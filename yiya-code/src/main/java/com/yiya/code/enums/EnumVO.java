package com.yiya.code.enums;

import lombok.Data;
import lombok.experimental.FieldNameConstants;

import java.io.Serializable;

/**
 * @author zhangxb
 * @date 2021/12/8
 */
@Data
@FieldNameConstants(asEnum = true)
public class EnumVO<K extends Serializable, V> {
    public K code;
    public V text;
}
