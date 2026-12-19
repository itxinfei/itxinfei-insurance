package com.itxinfei.insurance.sms.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.dto.sms.SmsSignVO;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.sms.service.ISmsSignService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @ClassName SmsSignController.java
 * @Description 短信签名controller
 */
@RestController
@RequestMapping("smsSign")
@Slf4j
public class SmsSignController {

    @Autowired
    ISmsSignService smsSignService;

    /**
     * @Description 签名列表
     * @param smsSignVO 查询条件
     * @return
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            public ResponseResult<Page<SmsSignVO>> findSmsSignVOPage(
        @RequestBody SmsSignVO smsSignVO,
        @PathVariable("pageNum") int pageNum,
        @PathVariable("pageSize") int pageSize) {
        Page<SmsSignVO> smsSignVOPage = smsSignService.findSmsSignVOPage(smsSignVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(smsSignVOPage);
    }

    /**
     * @Description 查询签名下拉框
     * @return
     */
    @PostMapping("list")
        public ResponseResult<List<SmsSignVO>> findSmsSignVOList() {
        List<SmsSignVO> smsSignVOPage = smsSignService.findSmsSignVOList();
        return ResponseResultBuild.successBuild(smsSignVOPage);
    }

    /**
     * @Description 添加签名
     * @param smsSignVO 对象信息
     * @return
     */
    @PostMapping
            ResponseResult<SmsSignVO> createSmsSign(@RequestBody SmsSignVO smsSignVO)  {
        SmsSignVO smsSignVOResult = smsSignService.addSmsSign(smsSignVO);
        return ResponseResultBuild.successBuild(smsSignVOResult);
    }

    /**
     * @Description 修改签名
     * @param smsSignVO 对象信息
     * @return
     */
    @PatchMapping
            ResponseResult<SmsSignVO> updateSmsSign(@RequestBody SmsSignVO smsSignVO)  {
        SmsSignVO smsSignVOResult = smsSignService.modifySmsSign(smsSignVO);
        return ResponseResultBuild.successBuild(smsSignVOResult);
    }

    @PostMapping("disable-enable")
            ResponseResult<SmsSignVO> disableEnable(@RequestBody SmsSignVO smsSignVO)  {
        SmsSignVO smsSignVoResult = smsSignService.disableEnable(smsSignVO);
        return ResponseResultBuild.successBuild(smsSignVoResult);
    }

}
