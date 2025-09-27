package cn.bugstack.domain.strategy.repository;


import cn.bugstack.domain.strategy.model.entity.StrategyAwardEntity;
import cn.bugstack.domain.strategy.model.entity.StrategyEntity;
import cn.bugstack.domain.strategy.model.entity.StrategyRuleEntity;
import cn.bugstack.domain.strategy.model.vo.RuleTreeVO;
import cn.bugstack.domain.strategy.model.vo.StrategyAwardRuleModelVO;
import cn.bugstack.domain.strategy.model.vo.StrategyAwardVO;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * Description: 策略仓储层接口
 * Author: yuki
 * CreateTime: 2025/9/5 15:52
 */

public interface IStrategyRepository {

    StrategyEntity getStrategyEntityByStrategyId(Long strategyId);

    List<StrategyAwardEntity> queryStrategyAwardList(Long strategyId);

    void storeStrategyAwardRateTableToRedis(String strategyId, BigDecimal rateRage, Map<Integer, Long> shuffledStrategyAwardRateTable);

    Integer getRateRange(Long strategyId);

    Long getLotteryResultAwardId(String strategyId, Integer random);

    StrategyRuleEntity getStrategyRuleEntityByStrategyIdAndRuleModel(Long strategyId, String ruleModel);

    String getStrategyRuleValue(Long strategyId, Long awardId, String ruleModel);

    String getStrategyRuleValue(Long strategyId, String ruleModel);

    StrategyAwardRuleModelVO getStrategyAwardRuleModelVOByStrategyIdAndAwardId(Long strategyId, Long awardId);

    RuleTreeVO getRuleTreeVOByTreeId(String treeId);

    void cacheStrategyAwardStock(List<StrategyAwardEntity> strategyAwardEntities);

    boolean substractAwardStock(String cacheKey);

    void sendStrategyAwardConsumeQueue(StrategyAwardVO strategyAwardVO);

    StrategyAwardVO takeStrategyAwardQueueValue();

    void updateAwardStock(Long strategyId, Long AwardId);

    StrategyAwardEntity queryStrategyAwardEntity(Long strategyId, Long awardId);
}
