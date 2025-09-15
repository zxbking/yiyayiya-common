package com.yiya.code.holder;

/**
 * 请求token
 *
 * @author zhangxb
 * @date 2022/11/13
 */
public class AuthTokenHolder {
    private static final ThreadLocal<String> AUTH_TOKEN_HOLDER = new ThreadLocal<>();

    public static String get() {
        return AUTH_TOKEN_HOLDER.get();
    }

    public static void set(String token) {
        AUTH_TOKEN_HOLDER.set(token);
    }

    public static void remove() {
        AUTH_TOKEN_HOLDER.remove();
    }
}
