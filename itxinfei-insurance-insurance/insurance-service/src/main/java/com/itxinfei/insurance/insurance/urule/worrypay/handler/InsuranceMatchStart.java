package com.itxinfei.insurance.insurance.urule.worrypay.handler;

import com.itxinfei.insurance.framework.commons.constant.worryfree.WorryFreeConstant;
import com.itxinfei.insurance.framework.rule.model.flow.ins.FlowContext;
import com.itxinfei.insurance.insurance.urule.anno.FlowName;
import com.itxinfei.insurance.insurance.urule.worrypay.FlowNodeAction;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * InsuranceMatchStart
 *
 * @describe: 产品匹配开始
 * @date: 2022/12/28 10:10
 */
@FlowName(WorryFreeConstant.FLOW_NAME_PRODUCT_MATCH_START)
public class InsuranceMatchStart implements FlowNodeAction {

    @Autowired
    RedissonClient redissonClient;

    @Override
    public void execute(FlowContext flowContext) {
        String userId = String.valueOf(flowContext.getVariable("id"));
        // redis队列的key
        String listKey = WorryFreeConstant.WORRYFREE_PREFIX + userId;
        // 往队列中添加数据
        for (String index : WorryFreeConstant.getProductMatchFlowList()) {
            redissonClient.getList(listKey).add(index);
        }
    }
}