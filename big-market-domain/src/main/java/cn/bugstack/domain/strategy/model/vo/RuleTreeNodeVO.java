package cn.bugstack.domain.strategy.model.vo;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Description: 决策树节点类
 * Author: yuki
 * CreateTime: 2025/9/17 21:03
 */

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RuleTreeNodeVO {

    private String treeId;

    private String ruleKey;

    private String ruleDesc;

    private String ruleValue;

    List<RuleTreeNodeLineVO> treeNodeLineVOList;
}
