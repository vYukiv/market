package cn.bugstack.domain.strategy.model.entity;


import cn.bugstack.domain.strategy.model.vo.AfterFilterScenarioVo;
import cn.bugstack.domain.strategy.repository.IStrategyRepository;
import lombok.*;
import lombok.extern.slf4j.Slf4j;

/**
 * Description: 过滤后执行动作实体类
 * Author: yuki
 * CreateTime: 2025/9/10 21:25
 */

@Data
@Slf4j
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ActionAfterFilterEntity<T extends ActionAfterFilterEntity.RaffleEntity> {

    private String code = AfterFilterScenarioVo.ALLOW.getCode();

    private String info = AfterFilterScenarioVo.ALLOW.getInfo();

    private String ruleModel;

    private T data;


    static public class RaffleEntity{


    }

    @EqualsAndHashCode(callSuper = true)
    @Data
    @Slf4j
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    static public class FilterBeforeRaffleEntity extends RaffleEntity{

        private Long strategyId;

        private String ruleWeightValueKey;

        private Long awardId;
    }

    @EqualsAndHashCode(callSuper = true)
    @Data
    @Slf4j
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    static public class FilterInRaffleEntity extends RaffleEntity{

        private Long strategyId;

    }

    static public class FilterAfterRaffleEntity extends RaffleEntity{

    }
}
