package com.yiya.code.beans;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * 类用途
 *
 * @author zhangxb
 * @date 2022/11/16
 */
@Data
@Builder
public class UserInfoSession implements Serializable {
    private static final long serialVersionUID = 8942336199066794497L;
    /**
     * 用户基本信息
     */
    private UserSession userSession;
    /**
     * 用户数据范围权限信息
     */
    private List<DataScopeColumn> dataScopeColumns;
    /**
     * 用户数据安全等级权限信息,key是apiCode
     */
    private Map<String, List<UserApiDataScopeColumn>> userApiDataScopeColumns;

}
