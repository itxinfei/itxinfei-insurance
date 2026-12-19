package com.itxinfei.insurance.trade.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @Description：退款记录表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_refund_record")
public class RefundRecord extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public RefundRecord(Long id, String dataState, Long tradeOrderNo, Long productOrderNo, String refundNo,
                        String companyNo, String tradeChannel, String refundStatus, String refundCode,
                        String refundMsg, String memo, BigDecimal refundAmount) {
        super(id, dataState);
        this.tradeOrderNo = tradeOrderNo;
        this.productOrderNo = productOrderNo;
        this.refundNo = refundNo;
        this.companyNo = companyNo;
        this.tradeChannel = tradeChannel;
        this.refundStatus = refundStatus;
        this.refundCode = refundCode;
        this.refundMsg = refundMsg;
        this.memo = memo;
        this.refundAmount = refundAmount;
    }

        private Long tradeOrderNo;

        private Long productOrderNo;

        private String refundNo;

        private String companyNo;

        private String tradeChannel;

        private String refundStatus;

        private String refundCode;

        private String refundMsg;

        private String memo;

        private BigDecimal refundAmount;

}
