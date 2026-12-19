package com.itxinfei.insurance.framework.commons.dto.trade;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @ClassName TradeVO.java
 * @Description 交易结果
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class TradeVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public TradeVO(Long id,String notifyUrl, String dataState, String openId, Long productOrderNo, Long tradeOrderNo, String tradeChannel,
                   String tradeState, String payeeName, Long payeeId, String payerName, Long payerId, BigDecimal tradeAmount,
                   BigDecimal refund, String isRefund, String resultCode, String resultMsg, String resultJson, String placeOrderCode,
                   String placeOrderMsg, String placeOrderJson, String memo, String qrCodeImageBase64, String outRequestNo,
                   BigDecimal operTionRefund, String authCode, String quitUrl, String returnUrl, String billType, Date billDate,
                   String billDownloadUrl, String companyNo) {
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
        this.memo = memo;
        this.qrCodeImageBase64 = qrCodeImageBase64;
        this.outRequestNo = outRequestNo;
        this.operTionRefund = operTionRefund;
        this.authCode = authCode;
        this.quitUrl = quitUrl;
        this.returnUrl = returnUrl;
        this.notifyUrl=notifyUrl;
        this.billType = billType;
        this.billDate = billDate;
        this.billDownloadUrl = billDownloadUrl;
        this.companyNo = companyNo;

    }

        private String openId;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long productOrderNo;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long tradeOrderNo;

        private String tradeChannel;

        private String tradeState;

        private String payeeName;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long payeeId;

        private String payerName;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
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

        private String memo;

        private String qrCodeImageBase64;

        private String outRequestNo;

        private BigDecimal operTionRefund;

        private String authCode;

        private String quitUrl;

        private String returnUrl;

        private String notifyUrl;

        private String billType;

        @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")//get
    protected Date billDate;

        private String billDownloadUrl;

        private String companyNo;

        private List<RefundRecordVO> refundRecordVOList;

        private AliPeriodicVO aliPeriodicVO;

}
