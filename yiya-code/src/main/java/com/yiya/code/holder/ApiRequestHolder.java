package com.yiya.code.holder;

import com.yiya.code.beans.log.ApiLog;

/**
 * 存储用户登录信息
 *
 * @author zhangxb
 * @date 2022/11/13
 */
public class ApiRequestHolder {
    private static final ThreadLocal<ApiLog> API_REQUEST_HOLDER = new ThreadLocal<>();

    public static ApiLog get() {
        return API_REQUEST_HOLDER.get();
    }

    public static void set(ApiLog apiRequest) {
        API_REQUEST_HOLDER.set(apiRequest);
    }

    public static void remove() {
        API_REQUEST_HOLDER.remove();
    }
}
