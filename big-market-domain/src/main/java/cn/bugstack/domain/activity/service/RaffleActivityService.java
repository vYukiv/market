package cn.bugstack.domain.activity.service;


import cn.bugstack.domain.activity.repository.IActivityRepository;
import org.springframework.stereotype.Service;

/**
 * Description: 抽奖活动实现类
 * Author: yuki
 * CreateTime: 2025/9/30 09:59
 */

@Service
public class RaffleActivityService extends AbstractRaffleActivity{

    public RaffleActivityService(IActivityRepository iActivityRepository){
        super(iActivityRepository);
    }

}
