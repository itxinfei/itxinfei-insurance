package com.itxinfei.insurance.trade.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.insurance.framework.commons.constant.trade.TradeConstant;
import com.itxinfei.insurance.framework.commons.utils.BeanConv;
import com.itxinfei.insurance.trade.mapper.RefundRecordMapper;
import com.itxinfei.insurance.trade.pojo.RefundRecord;
import com.itxinfei.insurance.trade.service.IRefundRecordService;
import com.itxinfei.insurance.framework.commons.dto.trade.RefundRecordVO;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Description： 退款记录服务实现类
 */
@Service
public class RefundRecordServiceImpl extends ServiceImpl<RefundRecordMapper, RefundRecord> implements IRefundRecordService {

    @Override
    public RefundRecord findRefundRecordByProductOrderNoAndSending(Long productOrderNo) {
        QueryWrapper<RefundRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RefundRecord::getProductOrderNo, productOrderNo)
                .eq(RefundRecord::getRefundStatus, TradeConstant.REFUND_STATUS_SENDING);
        return getOne(queryWrapper);
    }

    @Override
    public RefundRecord findRefundRecordByRefundNo(String refundNo) {
        QueryWrapper<RefundRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RefundRecord::getRefundNo, refundNo);
        return getOne(queryWrapper);
    }

    @Override
    public List<RefundRecordVO> findRefundRecordInProductOrderNo(List<Long> productOrderNos) {
        QueryWrapper<RefundRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(RefundRecord::getProductOrderNo, productOrderNos);
        return BeanConv.toBeanList(list(queryWrapper),RefundRecordVO.class);
    }
}
