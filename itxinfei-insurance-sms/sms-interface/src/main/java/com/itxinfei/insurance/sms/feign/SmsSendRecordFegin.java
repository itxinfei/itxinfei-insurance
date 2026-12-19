package com.itxinfei.insurance.sms.feign;

import com.itxinfei.insurance.framework.commons.dto.sms.SmsSendRecordVO;
import com.itxinfei.insurance.sms.hystrix.SmsSendRecordHystrix;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

/**
 * @ClassName SmsSendRecordFegin.java
 * @Description TODO
 */
@FeignClient(value = "sms-web",fallback = SmsSendRecordHystrix.class)
public interface SmsSendRecordFegin {

    /***
     * @description 查询回调结果的记录
     *
     * @return: com.itxinfei.easy.basic.ResponseResult<java.util.List<com.itxinfei.easy.vo.sms.SmsSendRecordVO>>
     */
    @PostMapping("/sms-send-record-feign/call-back-sms-send-records")
    List<SmsSendRecordVO> callBackSmsSendRecords();
}
