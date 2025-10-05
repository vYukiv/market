package cn.bugstack.domain.activity.service.chain;


import cn.bugstack.domain.activity.model.entity.ActivityCountEntity;
import cn.bugstack.domain.activity.model.entity.ActivityEntity;
import cn.bugstack.domain.activity.model.entity.ActivitySkuEntity;
import org.springframework.boot.context.event.SpringApplicationEvent;

/**
 * Description: 活动责任链抽象类
 * Author: yuki
 * CreateTime: 2025/10/4 17:43
 */

public abstract class AbstractActivityChain implements IActivityChain{

    private IActivityChain next;

    @Override
    public IActivityChain next(){
        return this.next;
    }

    @Override
    public IActivityChain appendNext(IActivityChain nextChainNode){
        this.next = nextChainNode;
        return nextChainNode;
    }



}
