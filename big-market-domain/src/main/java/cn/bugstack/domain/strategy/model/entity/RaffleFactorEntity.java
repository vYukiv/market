package cn.bugstack.domain.strategy.model.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Description: 抽奖参数类
 * Author: yuki
 * CreateTime: 2025/9/10 21:10
 */

@Data
@Slf4j
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RaffleFactorEntity {

    private String userId;
    private Long strategyId;
    private Long AwardId;

}
