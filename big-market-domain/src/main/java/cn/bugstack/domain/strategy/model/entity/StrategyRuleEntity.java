package cn.bugstack.domain.strategy.model.entity;


import cn.bugstack.types.common.Constants;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Description: 策略规则实体
 * Author: yuki
 * CreateTime: 2025/9/8 15:37
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Slf4j
public class StrategyRuleEntity {

    //策略id
    private Long strategyId;

    //奖品id
    private Long awardId;

    //抽奖策略类型
    private Integer ruleType;

    //抽奖策略类型
    private String ruleModel;

    //抽奖规则比值
    private String ruleValue;

    //抽奖规则描述
    private String ruleDesc;

    public Map<String, List<Long>> getWeigtAwardsMap(){
        Map<String, List<Long>> resultMap = new HashMap<>();
        String [] keyValuePairs =  this.ruleValue.split(Constants.SPACE);
        for (String pair : keyValuePairs) {
            log.info("pair is{}", pair);
            String[] parts = pair.split(Constants.COLON);
            String key = parts[0];
            String valueStr = parts[1];
            String[] valueParts = valueStr.split(",");
            List<Long> valueList = new ArrayList<>();
            for (String numStr : valueParts) {
                valueList.add(Long.parseLong(numStr));
            }
            resultMap.put(key, valueList);
        }
        return resultMap;
    }


}
