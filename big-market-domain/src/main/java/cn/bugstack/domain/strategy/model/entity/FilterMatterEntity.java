package cn.bugstack.domain.strategy.model.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Description: 抽奖过滤所需参数实体类
 * Author: yuki
 * CreateTime: 2025/9/10 21:20
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Slf4j
public class FilterMatterEntity {

    private  String userId;

    private Long StrategyId;

    private Long awardId;

    private String ruleModel;
}
