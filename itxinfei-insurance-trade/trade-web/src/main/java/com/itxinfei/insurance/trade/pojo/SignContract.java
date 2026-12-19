package com.itxinfei.insurance.trade.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @ClassName SignContract.java
 * @Description 签约合同
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_sign_contract")
public class SignContract extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public SignContract(String agreementNo, Long id, String dataState, String contractNo, String externalAgreementNo, String signState, String tradeChannel, String rulePeriodType, Long rulePeriod, BigDecimal ruleTotalAmount, BigDecimal ruleSingleAmount, Long ruleTotalPayments) {
        super(id, dataState);
        this.contractNo = contractNo;
        this.externalAgreementNo = externalAgreementNo;
        this.signState = signState;
        this.tradeChannel = tradeChannel;
        this.rulePeriodType = rulePeriodType;
        this.rulePeriod = rulePeriod;
        this.ruleTotalAmount = ruleTotalAmount;
        this.ruleSingleAmount = ruleSingleAmount;
        this.ruleTotalPayments = ruleTotalPayments;
        this.agreementNo = agreementNo;
    }

        private String contractNo;

        private String externalAgreementNo;

        private String agreementNo;

        private String signState;

        private String tradeChannel;

        private String rulePeriodType;

        private Long rulePeriod;

        private BigDecimal ruleTotalAmount;

        private BigDecimal ruleSingleAmount;

        private Long ruleTotalPayments;
}
