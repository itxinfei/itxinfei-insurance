package com.itxinfei.insurance.task.job;

import com.itxinfei.insurance.trade.feign.CommonPayFeign;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @ClassName TradeHandlerJob.java
 * @Description TODO
 */
@Component
public class TradeHandlerJob {

    @Autowired
    CommonPayFeign commonPayFeign;

    /**
     * 计划任务：同步支付结果
     * @param param
     * @return
     */
    @XxlJob(value = "trade-sync-payment")
    public void syncPayment(String param) {
        Boolean responseWrap = commonPayFeign.syncPaymentJob();
        if (responseWrap){
            XxlJobHelper.handleSuccess("计划任务：同步支付结果-成功");
        }
        XxlJobHelper.handleFail("计划任务：同步支付结果-失败");
    }

}
