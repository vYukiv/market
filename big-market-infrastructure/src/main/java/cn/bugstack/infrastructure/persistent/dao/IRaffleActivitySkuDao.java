package cn.bugstack.infrastructure.persistent.dao;


import cn.bugstack.infrastructure.persistent.po.RaffleActivityCount;
import cn.bugstack.infrastructure.persistent.po.RaffleActivitySku;
import org.apache.ibatis.annotations.Mapper;

/**
 * Description: 抽奖活动sku数据传输对象
 * Author: yuki
 * CreateTime: 2025/9/29 16:47
 */

@Mapper
public interface IRaffleActivitySkuDao {

    RaffleActivitySku queryRaffleActivitySkuBySku(Long sku);
}
