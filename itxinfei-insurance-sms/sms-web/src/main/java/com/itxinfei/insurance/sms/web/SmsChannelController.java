package com.itxinfei.insurance.sms.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.dto.sms.SmsChannelVO;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.sms.service.ISmsChannelService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @ClassName SmsChannelController.java
 * @Description 短信通道controller
 */
@RestController
@RequestMapping("smsChannel")
@Slf4j
public class SmsChannelController {

    @Autowired
    ISmsChannelService smsChannelService;

    /**
     * @Description 通道列表
     * @param smsChannelVO 查询条件
     * @return
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            public ResponseResult<Page<SmsChannelVO>> findSmsChannelVOPage(
            @RequestBody SmsChannelVO smsChannelVO,
            @PathVariable("pageNum") int pageNum,
            @PathVariable("pageSize") int pageSize) {
        Page<SmsChannelVO> smsChannelVOPage = smsChannelService.findSmsChannelVOPage(smsChannelVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(smsChannelVOPage);
    }

    /**
     * @Description 添加通道
     * @param smsChannelVO 对象信息
     * @return
     */
    @PostMapping
            ResponseResult<SmsChannelVO> createSmsChannel(@RequestBody SmsChannelVO smsChannelVO) {
        SmsChannelVO smsChannelVOResult = smsChannelService.createSmsChannel(smsChannelVO);
        return ResponseResultBuild.successBuild(smsChannelVOResult);
    }

    /**
     * @Description 修改通道
     * @param smsChannelVO 对象信息
     * @return
     */
    @PatchMapping
            ResponseResult<SmsChannelVO> updateSmsChannel(@RequestBody SmsChannelVO smsChannelVO) {
        SmsChannelVO smsChannelVOResult = smsChannelService.updateSmsChannel(smsChannelVO);
        return ResponseResultBuild.successBuild(smsChannelVOResult);
    }

    /**
     * @Description 删除通道
     * @param smsChannelVO 查询对象
     * @return
     */
    @DeleteMapping
            ResponseResult<Boolean> deleteSmsChannel(@RequestBody SmsChannelVO smsChannelVO ) {
        String[] checkedIds = smsChannelVO.getCheckedIds();
        Boolean flag = smsChannelService.deleteSmsChannel(checkedIds);
        return ResponseResultBuild.successBuild(flag);
    }

    /**
     * @Description 修改通道状态
     * @param smsChannelVO 查询对象
     * @return
     */
    @PostMapping("update-smsChannel-enableFlag")
            ResponseResult<SmsChannelVO> updateSmsChannelEnableFlag(@RequestBody SmsChannelVO smsChannelVO) {
        SmsChannelVO smsChannelVOResult = smsChannelService.updateSmsChannel(smsChannelVO);
        return ResponseResultBuild.successBuild(smsChannelVOResult);
    }

    /**
     * @Description 查询通道下拉框
     * @return
     */
    @PostMapping("list")
        public ResponseResult<List<SmsChannelVO>> findSmsChannelVOList() {
        List<SmsChannelVO> smsChannelVOs = smsChannelService.findSmsChannelVOList();
        return ResponseResultBuild.successBuild(smsChannelVOs);
    }
}
