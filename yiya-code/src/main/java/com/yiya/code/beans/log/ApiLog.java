package com.yiya.code.beans.log;

import java.io.Serializable;
import java.util.List;

import lombok.Data;
import lombok.ToString;

/**
 * web请求日志
 *
 * @author zhangxb
 * @date 2022/11/17
 */
@Data
@ToString
public class ApiLog implements Serializable {
    private static final long serialVersionUID = 821467961476392296L;
    /**
     * 接口注释
     **/
    private String apiDescription;
    /**
     * 请求编码
     */
    private String apiCode;
    /**
     * 接口版本
     */
    private Long apiVersion;
    /**
     * URL
     **/
    private String url;
    /**
     * 请求类型：req中获取
     */
    private String requestType;
    /**
     * 请求头
     **/
    private String requestHeads;
    /**
     * 请求参数
     **/
    private String requestParams;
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
     * 请求来源IP地址
     **/
    private String ip;
    /**
     * accessKey：从配置对象中获取
     */
    private String accessKey;
    /**
     * 签名：请求头中获取signature
     */
    private String signature;
    /**
     * userId：当前登录对象中获取
     */
    private String userId;
    /**
     * 请求时间：请求头中获取requestTime
     */
    private String requestTime;
    /**
     * 请求结束时间
     */
    private String requestEndTime;
    /**
     * 调用总耗时
     */
    private String callTotalTime;
    /**
     * 调用后端服务开始时间
     */
    private String callBackEndServiceStartTime;
    /**
     * 后端服务调用结束时间
     */
    private String backEndServiceInvocationOverTime;
    /**
     * 后端服务调用耗时
     */
    private String theBackEndServiceInvocationTimeConsuming;
    /**
     * 执行的SQL
     */
    private List<String> sqlList;
}
