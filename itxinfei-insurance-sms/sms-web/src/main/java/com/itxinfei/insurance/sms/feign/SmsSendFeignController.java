package com.itxinfei.insurance.sms.feign;

import com.itxinfei.insurance.framework.commons.dto.sms.SendMessageVO;
import com.itxinfei.insurance.framework.commons.dto.sms.SmsSendRecordVO;
import com.itxinfei.insurance.sms.service.ISmsSendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @ClassName SmsSendController.java
 * @Description 短信发送controller
 */
@RestController
@RequestMapping("sms-send-feign")
public class SmsSendFeignController {

    @Autowired
    ISmsSendService smsSendService;

    /***
     * @description 发送短信:削峰方式
     * @param sendMessageVO 发送对象
     */
    @PostMapping("send-sms-mq")
            Boolean sendSmsForMq(@RequestBody SendMessageVO sendMessageVO){
        Boolean flag = smsSendService.sendSmsForMq(sendMessageVO);
        return flag;
    }

    /***
     * @description 发送短信:非削峰方式
     * @param sendMessageVO 发送对象
     */
    @PostMapping("send-sms")
            Boolean sendSms(@RequestBody SendMessageVO sendMessageVO){
        Boolean flag = smsSendService.sendSms(sendMessageVO);
        return flag;
    }

    /***
     * @description 查询短信发送情况
     * @param smsSendRecordVO 发送记录
     * @return
     */
    @PostMapping("query-send-sms")
            Boolean querySendSms(@RequestBody SmsSendRecordVO smsSendRecordVO){
        Boolean flag = smsSendService.querySendSms(smsSendRecordVO);
        return flag;
    }

    /***
     * @description 重试发送
     * @param smsSendRecordVO
     * @return
     */
    @PostMapping("retry-send-sms")
            Boolean retrySendSms(@RequestBody SmsSendRecordVO smsSendRecordVO){
        Boolean flag = smsSendService.retrySendSms(smsSendRecordVO);
        return flag;
    }
}
