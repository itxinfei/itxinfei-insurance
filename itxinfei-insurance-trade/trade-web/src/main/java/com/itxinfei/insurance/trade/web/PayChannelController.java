package com.itxinfei.insurance.trade.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.enums.basic.BaseEnum;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.trade.face.PayChannelFace;
import com.itxinfei.insurance.framework.commons.dto.trade.PayChannelVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @ClassName PayChannelController.java
 * @Description 支付通道
 */
@RestController
@RequestMapping("pay-channel")
@Slf4j
public class PayChannelController {

    @Autowired
    PayChannelFace payChannelFace;

    /**
     * @Description 支付通道列表
     * @param payChannelVO 查询条件
     * @return
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            public ResponseResult<Page<PayChannelVO>> findPayChannelVOPage(
        @RequestBody PayChannelVO payChannelVO,
        @PathVariable("pageNum") int pageNum,
        @PathVariable("pageSize") int pageSize) {
        Page<PayChannelVO> payChannelVOPage = payChannelFace.findPayChannelVOPage(payChannelVO, pageNum, pageSize);
        return ResponseResultBuild.build(BaseEnum.SUCCEED,payChannelVOPage);
    }

    /**
     * @Description 添加支付通道
     * @param payChannelVO 对象信息
     * @return
     */
    @PostMapping
            ResponseResult<PayChannelVO> createPayChannel(@RequestBody PayChannelVO payChannelVO) {
        PayChannelVO payChannelVOResult = payChannelFace.createPayChannel(payChannelVO);
        return ResponseResultBuild.build(BaseEnum.SUCCEED,payChannelVOResult);
    }

    /**
     * @Description 修改支付通道
     * @param payChannelVO 对象信息
     * @return
     */
    @PatchMapping
            ResponseResult<Boolean> updatePayChannel(@RequestBody PayChannelVO payChannelVO) {
        Boolean flag = payChannelFace.updatePayChannel(payChannelVO);
        return ResponseResultBuild.build(BaseEnum.SUCCEED,flag);
    }

    @PatchMapping("dataState")
            ResponseResult<Boolean> updatePayChannelEnableFlag(@RequestBody PayChannelVO payChannelVO) {
        Boolean flag = payChannelFace.updatePayChannel(payChannelVO);
        return ResponseResultBuild.build(BaseEnum.SUCCEED,flag);
    }
}
