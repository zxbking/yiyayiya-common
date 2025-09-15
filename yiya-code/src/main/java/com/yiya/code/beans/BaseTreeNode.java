package com.yiya.code.beans;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author zhangxb
 */
@Data
public class BaseTreeNode implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 节点ID
     */
    private String id;

    /**
     * 父节点ID：顶级节点为0
     */
    private String pid;

    /**
     * 子节点
     */
    private List<BaseTreeNode> children;
}
