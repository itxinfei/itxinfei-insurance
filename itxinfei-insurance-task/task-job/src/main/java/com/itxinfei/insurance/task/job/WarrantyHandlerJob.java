package com.itxinfei.insurance.task.job;

import com.itxinfei.insurance.instance.feign.WarrantyFeign;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @ClassName WarrantyHandlerJob.java
 * @Description 保险合同处理任务
 */
@Component
public class WarrantyHandlerJob {

    @Autowired
    WarrantyFeign warrantyFeign;

    /**
     * 计划任务:周期代扣
     * @param param
     * @return
     */
    @XxlJob(value = "warranty-periodic-pay")
    public void execute(String param) {
        Boolean responseWrap = warrantyFeign.periodicPay();
        if (responseWrap){
            XxlJobHelper.handleSuccess("计划任务:周期代扣-成功");
        }
        XxlJobHelper.handleFail("计划任务:周期代扣-失败");

    }
}
