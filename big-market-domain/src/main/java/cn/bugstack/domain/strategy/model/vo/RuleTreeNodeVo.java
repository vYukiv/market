package cn.bugstack.domain.strategy.model.vo;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * Description: 决策树节点类
 * Author: yuki
 * CreateTime: 2025/9/17 21:03
 */

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RuleTreeNodeVo {

    private Integer treeId;

    private String ruleKey;

    private String ruleDesc;

    private String ruleVale;

    List<RuleTreeNodeLineVo> treeNodeLineVoList;
}
