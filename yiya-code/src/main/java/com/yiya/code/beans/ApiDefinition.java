package com.yiya.code.beans;

import com.yiya.code.enums.ApiTypeEnum;
import lombok.Builder;
import lombok.Data;
import org.springframework.web.bind.annotation.RequestMethod;

import java.io.Serializable;
import java.util.List;

/**
 * 类用途
 *
 * @author zhangxb
 * @date 2022/11/16
 */
@Data
@Builder
public class ApiDefinition implements Serializable {
    private static final long serialVersionUID = -8295208842146480142L;
    /**
     * 请求地址
     */
    private String apiPath;
    /**
     * 请求编码
     */
    private String apiCode;
    /**
     * 请求方式
     */
    private List<RequestMethod> method;
    /**
     * 接口类型
     */
    private ApiTypeEnum apiTypeEnum;
}
