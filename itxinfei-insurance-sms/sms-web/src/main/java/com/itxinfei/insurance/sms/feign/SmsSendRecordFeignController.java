package com.itxinfei.insurance.sms.feign;

import com.itxinfei.insurance.framework.commons.dto.sms.SmsSendRecordVO;
import com.itxinfei.insurance.sms.service.ISmsSendRecordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @ClassName SmsSendRecordController.java
 * @Description 发送记录Controller
 */
@RestController
@RequestMapping("sms-send-record-feign")
@Slf4j
public class SmsSendRecordFeignController {

    @Autowired
    ISmsSendRecordService smsSendRecordService;

    @PostMapping("call-back-sms-send-records")
        List<SmsSendRecordVO> callBackSmsSendRecords(){
        List<SmsSendRecordVO> smsSendRecords = smsSendRecordService.callBackSmsSendRecords();
        return smsSendRecords;
    }

}
