package com.yiya.code.constant;

import java.util.Arrays;
import java.util.List;

/**
 * 系统全局常量
 *
 * @author zhangxb
 * @date 2022/11/13
 */
public interface SysConstant {
    /**
     * 匿名用户-未登录
     **/
    String ANONYMOUS_USER = "anonymous";
    /**
     * 成功标记
     */
    Integer SUCCESS = 1;
    /**
     * 失败标记
     */
    Integer FAIL = 0;
    /**
     * 请求头 token 编码
     */
    String HEADER_TOKEN_KEY = "Authorization";
    /**
     * 客户端信息
     */
    String CLIENT_INFO_KEY = "client-info";
    /**
     * auth标志前缀
     */
    String AUTHORIZATION_PREFIX = "Bearer ";
    /**
     * 链路全局ID
     */
    String TRACE_ID = "trace_uuid";
    /**
     * 接口版本
     */
    String API_VERSION_KEY = "apiVersion";

    String NO_DESC = "no desc";
    /**
     * 请求日志中受限制不显示内容的字段
     **/
    List<String> REQUEST_IGNORE_PARAMS = Arrays.asList("password", "file", "files");
    /**
     * 受限制的支持类型
     */
    String LIMIT_SUPPORT_TYPE_TXT = "受限制的支持类型";
}
