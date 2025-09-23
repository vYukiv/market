package cn.bugstack.infrastructure.persistent.po;


import lombok.Data;

import java.util.Date;

/**
 * Description: 决策树根
 * Author: yuki
 * CreateTime: 2025/9/18 16:41
 */

@Data
public class RuleTree {

    /** 自增ID */
    private Long id;
    /** 规则树ID */
    private String treeId;
    /** 规则树名称 */
    private String treeName;
    /** 规则树描述 */
    private String treeDesc;
    /** 规则根节点 */
    private String treeRootNodeKey;
    /** 创建时间 */
    private Date createTime;
    /** 更新时间 */
    private Date updateTime;

}

