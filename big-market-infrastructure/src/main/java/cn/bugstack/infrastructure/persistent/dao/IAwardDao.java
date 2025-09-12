package cn.bugstack.infrastructure.persistent.dao;

import cn.bugstack.infrastructure.persistent.po.Award;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * Description: 奖品数据传输对象
 * Author: yuki
 * CreateTime: 2025/9/3 17:30
 */

@Mapper
public interface IAwardDao {

    List<Award> queryAwardList();
}
