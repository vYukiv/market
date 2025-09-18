package cn.bugstack.domain.strategy.service.rule.chain;


/**
 * Description: 责任链抽象类
 * Author: yuki
 * CreateTime: 2025/9/16 16:48
 */

public abstract class AbstractLogicChain implements ILogicChain{

    private ILogicChain next;

    public abstract String ruleModel();

    @Override
    public ILogicChain appendNext(ILogicChain iLogicChain){
        this.next = iLogicChain;
        return this.next;
    }

    @Override
    public ILogicChain next() {
        return this.next;
    }
}
