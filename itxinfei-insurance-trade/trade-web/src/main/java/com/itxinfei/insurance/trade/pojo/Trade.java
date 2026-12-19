package com.itxinfei.insurance.trade.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @Description：交易订单表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_trade")
public class Trade extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public Trade(Long id, String dataState, String openId, Long productOrderNo, Long tradeOrderNo, String tradeChannel, String tradeState, String payeeName, Long payeeId, String payerName, Long payerId, BigDecimal tradeAmount, BigDecimal refund, String isRefund, String resultCode, String resultMsg, String resultJson, String placeOrderCode, String placeOrderMsg, String placeOrderJson, String companyNo, String memo) {
        super(id, dataState);
        this.openId = openId;
        this.productOrderNo = productOrderNo;
        this.tradeOrderNo = tradeOrderNo;
        this.tradeChannel = tradeChannel;
        this.tradeState = tradeState;
        this.payeeName = payeeName;
        this.payeeId = payeeId;
        this.payerName = payerName;
        this.payerId = payerId;
        this.tradeAmount = tradeAmount;
        this.refund = refund;
        this.isRefund = isRefund;
        this.resultCode = resultCode;
        this.resultMsg = resultMsg;
        this.resultJson = resultJson;
        this.placeOrderCode = placeOrderCode;
        this.placeOrderMsg = placeOrderMsg;
        this.placeOrderJson = placeOrderJson;
        this.companyNo = companyNo;
        this.memo = memo;
    }

        private String openId;

        private Long productOrderNo;

        private Long tradeOrderNo;

        private String tradeChannel;

        private String tradeState;

        private String payeeName;

        private Long payeeId;

        private String payerName;

        private Long payerId;

        private BigDecimal tradeAmount;

        private BigDecimal refund;

        private String isRefund;

        private String resultCode;

        private String resultMsg;

        private String resultJson;

        private String placeOrderCode;

        private String placeOrderMsg;

        private String placeOrderJson;

        private String companyNo;

        private String memo;

}
