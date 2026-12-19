package com.itxinfei.insurance.sms.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.dto.sms.SmsSendRecordVO;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.sms.service.ISmsSendRecordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @ClassName SmsSendRecordController.java
 * @Description 发送记录Controller
 */
@RestController
@RequestMapping("sms-send-record")
@Slf4j
public class SmsSendRecordController {

    @Autowired
    ISmsSendRecordService smsSendRecordService;

    /**
     * @Description 发送记录列表
     * @param smsSendRecordVO 查询条件
     * @return
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            public ResponseResult<Page<SmsSendRecordVO>> findSmsSendRecordVOPage(
        @RequestBody SmsSendRecordVO smsSendRecordVO,
        @PathVariable("pageNum") int pageNum,
        @PathVariable("pageSize") int pageSize) {
        Page<SmsSendRecordVO> smsSendRecordVOPage =
                smsSendRecordService.findSmsSendRecordVOPage(smsSendRecordVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(smsSendRecordVOPage);
    }

    /**
     * @Description 查找发送记录
     * @param smsSendRecordId 登录名
     * @return
     */
    @PostMapping("{smsSendRecordId}")
            ResponseResult<SmsSendRecordVO> findSmsSendRecordBySmsSendRecordId(@PathVariable("smsSendRecordId") Long smsSendRecordId) {
        SmsSendRecordVO smsSendRecordVO = smsSendRecordService.findSmsSendRecordBySmsSendRecordId(smsSendRecordId);
        return ResponseResultBuild.successBuild(smsSendRecordVO);
    }

    @PostMapping("retrySendSms")
            ResponseResult<Boolean> retrySendSms(@RequestBody SmsSendRecordVO smsSendRecordVO) {
        Boolean flag = smsSendRecordService.retrySendSms(smsSendRecordVO);
        return ResponseResultBuild.successBuild(flag);
    }

}
