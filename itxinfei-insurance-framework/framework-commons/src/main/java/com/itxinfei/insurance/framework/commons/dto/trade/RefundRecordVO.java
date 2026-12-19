package com.itxinfei.insurance.framework.commons.dto.trade;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * @Description：
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class RefundRecordVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public RefundRecordVO(Long id, String dataState, Long tradeOrderNo, Long productOrderNo, String refundNo, String tradeChannel, String refundStatus, String refundCode, String refundMsg, String memo, BigDecimal refundAmount, String companyNo) {
        super(id, dataState);
        this.tradeOrderNo = tradeOrderNo;
        this.productOrderNo = productOrderNo;
        this.refundNo = refundNo;
        this.tradeChannel = tradeChannel;
        this.refundStatus = refundStatus;
        this.refundCode = refundCode;
        this.refundMsg = refundMsg;
        this.memo = memo;
        this.refundAmount = refundAmount;
        this.companyNo = companyNo;
    }

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long tradeOrderNo;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long productOrderNo;

        private String refundNo;

        private String tradeChannel;

        private String refundStatus;

        private String refundCode;

        private String refundMsg;

        private String memo;

        private BigDecimal refundAmount;

        private String companyNo;
}
