package com.itxinfei.insurance.sms.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.dto.sms.SmsTemplateVO;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.sms.service.ISmsTemplateService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @ClassName SmsTemplateController.java
 * @Description 短信模板controller
 */
@RestController
@RequestMapping("smsTemplate")
@Slf4j
public class SmsTemplateController {

    @Autowired
    ISmsTemplateService smsTemplateService;

    /**
     * @Description 模板列表
     * @param smsTemplateVO 查询条件
     * @return
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            public ResponseResult<Page<SmsTemplateVO>> findSmsTemplateVOPage(
        @RequestBody SmsTemplateVO smsTemplateVO,
        @PathVariable("pageNum") int pageNum,
        @PathVariable("pageSize") int pageSize) {
        Page<SmsTemplateVO> smsTemplateVOPage = smsTemplateService.findSmsTemplateVOPage(smsTemplateVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(smsTemplateVOPage);
    }

    /**
     * @Description 添加模板
     * @param smsTemplateVO 对象信息
     * @return
     */
    @PostMapping
            ResponseResult<SmsTemplateVO> createSmsTemplate(@RequestBody SmsTemplateVO smsTemplateVO) {
        SmsTemplateVO smsTemplateVOResult = smsTemplateService.addSmsTemplate(smsTemplateVO);
        return ResponseResultBuild.successBuild(smsTemplateVOResult);
    }

    /**
     * @Description 修改模板
     * @param smsTemplateVO 对象信息
     * @return
     */
    @PatchMapping
            ResponseResult<SmsTemplateVO> updateSmsTemplate(@RequestBody SmsTemplateVO smsTemplateVO) {
        SmsTemplateVO smsTemplateVOResult = smsTemplateService.modifySmsTemplate(smsTemplateVO);
        return ResponseResultBuild.successBuild(smsTemplateVOResult);
    }

    @PostMapping("disable-enable")
            ResponseResult<SmsTemplateVO> disableEnable(@RequestBody SmsTemplateVO smsTemplateVO) {
        SmsTemplateVO smsTemplateVOResult = smsTemplateService.disableEnable(smsTemplateVO);
        return ResponseResultBuild.successBuild(smsTemplateVOResult);
    }

}
