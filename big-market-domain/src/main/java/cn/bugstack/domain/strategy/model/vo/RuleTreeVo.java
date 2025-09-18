package cn.bugstack.domain.strategy.model.vo;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * Description: 决策树根节点类
 * Author: yuki
 * CreateTime: 2025/9/17 21:02
 */

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RuleTreeVo {

    private Integer treeId;

    private String treeName;

    private String treeDesc;

    //决策树的根节点规则字符串
    private String treeRootNode;

    //规则与节点映射map
    Map<String, RuleTreeNodeVo> treeNodeMap;

}
