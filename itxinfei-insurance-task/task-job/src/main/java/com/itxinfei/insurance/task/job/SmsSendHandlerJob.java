package com.itxinfei.insurance.task.job;

import com.itxinfei.insurance.framework.commons.dto.sms.SmsSendRecordVO;
import com.itxinfei.insurance.sms.feign.SmsSendFeign;
import com.itxinfei.insurance.sms.feign.SmsSendRecordFegin;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @Description：同步短信发送结果
 */
@Component
public class SmsSendHandlerJob {

    @Autowired
    SmsSendFeign smsSendFeign;

    @Autowired
    SmsSendRecordFegin smsSendRecordFegin;

    /***
     * @description 短信发生接口同步
     * @param param
     * @return
     */
    @XxlJob(value = "sendHandlerJob")
    public void execute(String param) {
        List<SmsSendRecordVO> smsSendRecordVOs = smsSendRecordFegin.callBackSmsSendRecords();
        for (SmsSendRecordVO smsSendRecord : smsSendRecordVOs) {
            smsSendFeign.querySendSms(smsSendRecord);
        }
        XxlJobHelper.handleSuccess("执行-短信发送同步-成功");
    }

}
