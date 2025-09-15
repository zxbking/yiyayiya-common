package com.yiya.code.beans.log;

import java.io.Serializable;

import lombok.Builder;
import lombok.Data;

/**
 * 类用途
 *
 * @author zhangxb
 * @date 2022/11/14
 */
@Data
@Builder
public class ApiSqlLog implements Serializable {
    private static final long serialVersionUID = -3334918634229531730L;
    /**
     * 请求ID
     */
    private String requestId;
    /**
     * 调用链路跟踪ID：全链路唯一标识，从请求头中获取；不存在时，进行初始化
     */
    private String callLinkTrackingId;
    /**
     * 当前调用节点调用ID：被请求时，进行初始化
     */
    private String callEachInvocationNodeId;
    /**
     * 上一个调用节点ID：被请求时，从请求头里面获取被请求的调用节点
     */
    private String internalConversionRequestId;
    /**
     * SQLID
     */
    private String sqlId;
    /**
     * 执行SQL
     */
    private String sql;
    /**
     * 记录时间
     */
    private Long logTime;
}
