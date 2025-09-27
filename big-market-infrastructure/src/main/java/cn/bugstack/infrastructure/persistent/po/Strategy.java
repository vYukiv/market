package cn.bugstack.infrastructure.persistent.po;


import lombok.Data;

import java.util.Date;

/**
 * Description: 抽奖策略类
 * Author: yuki
 * CreateTime: 2025/9/3 16:25
 */
@Data
public class Strategy {

    //自增id
    private Long  id;

    //策略id
    private Long strategyId;

    //策略描述
    private String strategyDesc;

    //策略模型
    private String ruleModels;

    //创建时间
    private Date createTime;

    //更新时间
    private String updateTime;

}
