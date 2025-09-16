package cn.bugstack.domain.strategy.model.entity;


import cn.bugstack.types.common.Constants;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

/**
 * Description: 策略实体类
 * Author: yuki
 * CreateTime: 2025/9/8 14:37
 */

@Data
@Builder
@Slf4j
@NoArgsConstructor
@AllArgsConstructor
public class StrategyEntity {

    //策略id
    private Long strategyId;

    //策略描述
    private String strategyDesc;

    //策略模型
    private String ruleModel;

    public String[] getRuleModels(){
        if(!StringUtils.isBlank(ruleModel)){
            return this.ruleModel.split(Constants.SPLIT);
        }
        return null;
    }

    public String getWeight(){
        String ruleModel = this.ruleModel;
        if(StringUtils.isBlank(ruleModel)){
            return null;
        }
        String[] ruleModels = ruleModel.split(",");
        for(String item : ruleModels){
            log.info(item);
            if(item.equals("rule_weight")){
                return "rule_weight";
            }
        }
        return null;
    }

}
