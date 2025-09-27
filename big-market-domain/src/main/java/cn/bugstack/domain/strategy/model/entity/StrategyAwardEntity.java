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

    private Long strategyId;

    private Long awardId;

    private String awardTitle;

    private String awardSubtitle;

    private Integer sort;

    private BigDecimal awardRate;

    private Integer awardCount;

    private Integer awardCountSurplus;


}
