package com.yiya.code.beans.log;

import org.apache.commons.lang3.StringUtils;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 系统调用日志
 *
 * @author zhangxb
 * @date 2023/1/14
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SystemCallLog {
    /**
     * 服务组名称
     */
    private String serviceGroupName;
    /**
     * 服务名称-微服务中服务名
     */
    private String serviceName;
    /**
     * 实例名称：本服务的IP端口信息
     */
    private String instanceName;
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
     * 请求ID：req中的reqid
     */
    private String requestId;
    /**
     * 请求时间：请求头中获取requestTime
     */
    private String requestTime;
    /**
     * 调用总耗时
     */
    private String callTotalTime;
    /**
     * 请求结束时间
     */
    private String requestEndTime;
    /**
     * 请求类型：req中获取
     */
    private String requestType;
    /**
     * 签名：请求头中获取signature
     */
    private String signature;
    /**
     * accessKey：从配置对象中获取
     */
    private String accessKey;
    /**
     * userId：当前登录对象中获取
     */
    private String userId;
    /**
     * 输入参数-默认不存请求参数
     */
    private String inputParameter;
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
     * 日志打印时间
     */
    private String logPrintingTime;
    /**
     * 是否成功
     */
    private String success;
    /**
     * 输出参数-默认不存储返回信息
     */
    private String outputParameters;
    /**
     * 错误类型-存储一类的类名例如java.lang.ClassCircularityError
     */
    private String wrongType;
    /**
     * 错误代码
     */
    private String errorCode;
    /**
     * 错误信息
     */
    private String errorMessage;

    // public static LogTemple build(WebLogEnhance webLogEnhance) {
    // return LogTemple.builder().logPrintingTime(DateUtil.now()).instanceName(webLogEnhance.getDyzAppCode())
    // .callLinkTrackingId("").callEachInvocationNodeId(webLogEnhance.getKfzInterfaceId())
    // .serviceName(webLogEnhance.getKfzAppCode()).requestId(webLogEnhance.getRequestId())
    // .internalConversionRequestId(webLogEnhance.getServiceIp()).requestType(webLogEnhance.getMethod())
    // .requestTime(webLogEnhance.getSpendTime()).accessKey(webLogEnhance.getAccessKey()).signature("")
    // .callBackEndServiceStartTime(DateUtil.formatDateTime(DateUtil.date(webLogEnhance.getStart())))
    // .success(
    // repAscii(webLogEnhance.getResponseStatus() != null ? webLogEnhance.getResponseStatus().toString() : ""))
    // .wrongType("").errorCode(repAscii(webLogEnhance.getErrorCode()))
    // .errorMessage(repAscii(webLogEnhance.getExceptionMessage()))
    // .callTotalTime((webLogEnhance.getEnd() - webLogEnhance.getStart()) + "")
    // .theBackEndServiceInvocationTimeConsuming((webLogEnhance.getEndTime() - webLogEnhance.getStartTime()) + "")
    // .backEndServiceInvocationOverTime(DateUtil.formatDateTime(DateUtil.date(webLogEnhance.getEndTime())))
    // .requestEndTime(DateUtil.formatDateTime(DateUtil.date(webLogEnhance.getEnd()))).serviceGroupName("")
    // .userId(repAscii(webLogEnhance.getUsername())).inputParameter("").outputParameters("").build();
    // }

    public static String repAscii(String text) {
        if (StringUtils.isNotBlank(text)) {
            return text.replaceAll("\\|", "'" + ((int)'|') + "'");
        } else {
            return "";
        }
    }

}
