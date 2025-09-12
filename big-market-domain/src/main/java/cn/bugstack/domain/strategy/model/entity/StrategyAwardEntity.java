package cn.bugstack.domain.strategy.model.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Description: 策略明细实体对象
 * Author: yuki
 * CreateTime: 2025/9/5 14:47
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class StrategyAwardEntity {

    //策略id
    private Long strategyId;

    //奖品id
    private Long awardId;

    //奖品概率
    private BigDecimal awardRate;

    //奖品库存总量
    private Integer awardCount;

    //奖品剩余库存
    private Integer awardCountSurplus;


}
