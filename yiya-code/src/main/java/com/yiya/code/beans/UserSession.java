package com.yiya.code.beans;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * 用户号信息
 *
 * @author zhangxb
 * @date 2022/11/13
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserSession implements Serializable {
    private static final long serialVersionUID = -8484516449656299698L;
    /**
     * 用户ID
     */
    private String userId;
    /**
     * 用户编码
     */
    private String userCode;
    /**
     * 用户身份编码
     */
    private String userIdentityCode;
    /**
     * 安全等级
     */
    private Integer safeLevel;
    /**
     * 登录账号
     */
    private String accountName;
    /**
     * 用户名
     */
    private String name;
    /**
     * 机构编码
     */
    private String taxCode;
    /**
     * 机构名称
     */
    private String taxName;
    /**
     * 角色编码
     */
    private List<String> roles;
    /**
     * 特殊角色编码
     */
    private List<String> saRoles;
    /**
     * 是否重点项目管理单位
     */
    private Boolean isKeyProjectManager;
    /**
     * 是否标签牵头单位
     */
    private Boolean isKeyProjectOperator;
    /**
     * 是否标签管理员
     */
    private Boolean isLabelManager;
    /**
     * 是否标签超级管理员
     */
    private Boolean isLabelAdmin;

    /**
     * 是否拥有指定特殊权限
     * @param code
     * @return
     */
    public Boolean isSpecialAuthorityRole(String code){
        return saRoles.contains(code);
    }

    /**
     * 鉴权信息
     */
    private String clientInfo;
}
