package com.yiya.code.holder;

import org.apache.commons.lang3.StringUtils;

import com.yiya.code.beans.UserSession;
import com.yiya.code.constant.SysConstant;

/**
 * 存储用户登录信息
 *
 * @author zhangxb
 * @date 2022/11/13
 */
public class UserSessionHolder {
    private static final ThreadLocal<UserSession> USER_SESSION_HOLDER = new ThreadLocal<>();

    public static UserSession get() {
        UserSession userSession = USER_SESSION_HOLDER.get();
        if (userSession == null || StringUtils.isBlank(userSession.getUserCode())) {
            userSession = UserSession.builder().userCode(SysConstant.ANONYMOUS_USER).build();
        }
        return userSession;
    }

    public static void set(UserSession userSession) {
        USER_SESSION_HOLDER.set(userSession);
    }

    public static void remove() {
        USER_SESSION_HOLDER.remove();
    }
}
