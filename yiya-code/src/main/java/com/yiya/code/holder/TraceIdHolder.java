package com.yiya.code.holder;

/**
 * 链路ID
 *
 * @author zhangxb
 * @date 2022/11/13
 */
public class TraceIdHolder {
    private static final ThreadLocal<String> TRACE_ID_HOLDER = new ThreadLocal<>();

    public static String get() {
        return TRACE_ID_HOLDER.get();
    }

    public static void set(String traceId) {
        TRACE_ID_HOLDER.set(traceId);
    }

    public static void remove() {
        TRACE_ID_HOLDER.remove();
    }
}
