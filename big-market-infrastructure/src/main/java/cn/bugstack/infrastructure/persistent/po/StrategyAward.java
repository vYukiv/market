package cn.bugstack.infrastructure.persistent.po;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

/**
 * Description: 策略奖品明细配置
 * Author: yuki
 * CreateTime: 2025/9/3 16:53
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StrategyAward {

    //自增id
    private Long id;

    //策略id
    private Long strategyId;

    //奖品id
    private Long awardId;

    //奖品标题
    private String awardTitle;

    //抽奖副标题
    private String awardSubtitle;

    //规则模型
    private String ruleModels;

    //奖品排序
    private Integer sort;

    //奖品中奖概率
    private BigDecimal awardRate;

    //奖品剩余库存
    private Integer awardCountSurplus;

    //奖品库存总量
    private Integer awardCount;

    //更新时间
    private Date updateTime;

    //创建时间
    private Date createTime;


}
