package com.itxinfei.insurance.sms.hystrix;

import com.itxinfei.insurance.framework.commons.dto.sms.SmsSendRecordVO;
import com.itxinfei.insurance.sms.feign.SmsSendRecordFegin;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @ClassName SmsSendRecordHystrix.java
 * @Description TODO
 */
@Component
public class SmsSendRecordHystrix implements SmsSendRecordFegin {

    @Override
    public List<SmsSendRecordVO> callBackSmsSendRecords() {
        return null;
    }
}
