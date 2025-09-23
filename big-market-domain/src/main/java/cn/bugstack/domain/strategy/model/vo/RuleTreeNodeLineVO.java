package cn.bugstack.domain.strategy.model.vo;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Description: 决策树节点间连接类
 * Author: yuki
 * CreateTime: 2025/9/17 21:04
 */

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RuleTreeNodeLineVO {

    private String treeId;

    private String ruleNodeFrom;

    private String ruleNodeTo;

    private RuleLimitTypeVO ruleLimitType;

    private AfterFilterScenarioVO afterFilterScenarioVo;


}
