package cn.bugstack.infrastructure.persistent.po;


import lombok.Data;

import java.util.Date;

/**
 * Description: 策略规则
 * Author: yuki
 * CreateTime: 2025/9/3 17:03
 */

@Data
public class StrategyRule {

    //自增id
    private Long id;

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

    //策略更新时间
    private Date updateTime;

    //规则创建时间
    private Date createTime;
}
