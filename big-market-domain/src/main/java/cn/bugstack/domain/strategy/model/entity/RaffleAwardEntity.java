package cn.bugstack.domain.strategy.model.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Description: 抽奖奖品实体类
 * Author: yuki
 * CreateTime: 2025/9/10 21:13
 */

@Data
@Slf4j
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RaffleAwardEntity {

    //奖品id
    private Long awardId;

    //策略id
    private Long strategyId;

    private Integer sort;

    //奖品对接标识
    private String awardKey;

    //奖品配置
    private String awardConfig;

    //奖品描述
    private String awardDesc;
}
