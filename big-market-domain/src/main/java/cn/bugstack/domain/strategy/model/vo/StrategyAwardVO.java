package cn.bugstack.domain.strategy.model.vo;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Description: 策略奖品值对象
 * Author: yuki
 * CreateTime: 2025/9/21 10:14
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StrategyAwardVO {

    private Long strategyId;

    private Long awardId;

}
