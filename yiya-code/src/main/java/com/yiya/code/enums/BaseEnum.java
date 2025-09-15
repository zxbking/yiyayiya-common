package com.yiya.code.enums;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

/**
 * 枚举类的基类，常见公共方法
 *
 * @author zhangxb
 * @date 2021/12/8
 */
public interface BaseEnum<K extends Serializable, V extends Serializable> {

    /**
     * 获取key
     *
     * @return key
     */
    K getCode();

    /**
     * 获取value
     *
     * @return value
     */
    default V getText() {
        return null;
    }

    /**
     * 将枚举类的内容转换成下拉列表
     *
     * @param enumClass
     *            枚举类
     * @param <K>
     *            key的类型
     * @param <V>
     *            value的类型
     * @param <T>
     *            枚举类对象
     * @return 下拉列表
     */
    static <K extends Serializable, V extends Serializable, T extends BaseEnum<K, V>> List<EnumVO<K, V>>
        valuesToList(Class<T> enumClass) {
        T[] arr = enumClass.getEnumConstants();
        return valuesToList(Arrays.asList(arr));
    }

    /**
     * 将枚举列表的内容转换成下拉列表
     *
     * @param list
     *            枚举列表
     * @param <K>
     *            key的类型
     * @param <V>
     *            value的类型
     * @param <T>
     *            枚举类对象
     * @return 下拉列表
     */
    static <K extends Serializable, V extends Serializable, T extends BaseEnum<K, V>> List<EnumVO<K, V>>
        valuesToList(List<T> list) {
        List<EnumVO<K, V>> opsList = new ArrayList<>(list.size());
        for (T t : list) {
            EnumVO<K, V> enumDTO = new EnumVO<>();
            enumDTO.setCode(t.getCode());
            enumDTO.setText(t.getText());
            opsList.add(enumDTO);
        }
        return opsList;
    }

    /**
     * 根据K获取对呀的枚举
     *
     * @param enumClass
     *            枚举类
     * @param code
     *            k的值
     * @param <K>
     *            key的类型
     * @param <T>
     *            枚举类对象
     * @return 枚举
     */
    static <K extends Serializable, T extends BaseEnum<K, ?>> T getByCode(Class<T> enumClass, K code) {
        T[] arr = enumClass.getEnumConstants();
        for (T t : arr) {
            if (t.getCode().equals(code)) {
                return t;
            }
        }
        return null;
    }

    /**
     * 根据K获取对呀的V值
     *
     * @param enumClass
     *            枚举类
     * @param code
     *            k的值
     * @param <K>
     *            key的类型
     * @param <V>
     *            value的类型
     * @param <T>
     *            枚举类对象
     * @return V值
     */
    static <K extends Serializable, V extends Serializable, T extends BaseEnum<K, V>> V
        getTextByCode(Class<T> enumClass, K code) {
        T t = getByCode(enumClass, code);
        if (t == null) {
            return null;
        }
        return t.getText();
    }

    /**
     * 根据指定指端和指定指端的结果值，获取枚举
     *
     * @param enumClass
     *            枚举类
     * @param getKeyFunction
     *            获取key的function
     * @param o
     *            k的值
     * @param <O>
     *            k的类型
     * @param <T>
     *            枚举的类型
     * @return k的值
     */
    static <O extends Serializable, T extends BaseEnum<?, ?>> T getByCode(Class<T> enumClass,
        Function<T, O> getKeyFunction, O o) {
        T[] arr = enumClass.getEnumConstants();
        for (T t : arr) {
            if (getKeyFunction.apply(t).equals(o)) {
                return t;
            }
        }
        return null;
    }

    /**
     *
     * @param enumClass
     *            枚举类
     * @param getKeyFunction
     *            获取key的function
     * @param o
     *            k的值
     * @param getValueFunction
     *            获取value的function
     * @param <O>
     *            k的类型
     * @param <N>
     *            V的类型
     * @param <T>
     *            枚举的类型
     * @return k的值
     */
    static <O extends Serializable, N extends Serializable, T extends BaseEnum<?, ?>> N
        getTextByCode(Class<T> enumClass, Function<T, O> getKeyFunction, O o, Function<T, N> getValueFunction) {
        T t = getByCode(enumClass, getKeyFunction, o);
        if (t == null) {
            return null;
        }
        return getValueFunction.apply(t);
    }

    /**
     * 根据字段名和预期值找出对呀的枚举
     *
     * @param enumClass
     *            枚举类
     * @param column
     *            字段名
     * @param code
     *            字段对呀的值
     * @return
     */
    static BaseEnum<? extends Serializable, ? extends Serializable> getByColunm(
        Class<? extends BaseEnum<? extends Serializable, ? extends Serializable>> enumClass, String column,
        Serializable code) {
        BaseEnum[] arr = enumClass.getEnumConstants();
        Field[] declaredFields = enumClass.getDeclaredFields();
        Field field =
            Arrays.asList(declaredFields).stream().filter(o -> o.getName().equals(column)).findFirst().orElse(null);
        if (field == null) {
            return null;
        }
        for (BaseEnum<? extends Serializable, ? extends Serializable> t : arr) {
            try {
                if (code.equals(field.get(t))) {
                    return t;
                }
            } catch (IllegalAccessException e) {
                break;
            }
        }
        return null;
    }

}
