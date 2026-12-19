package com.itxinfei.insurance.framework.commons.dto.trade;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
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
public class SignContractVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public SignContractVO(String agreementNo, Long id, String dataState, String contractNo, String externalAgreementNo, String signState, String tradeChannel, String rulePeriodType, Long rulePeriod, BigDecimal ruleTotalAmount, BigDecimal ruleSingleAmount, Long ruleTotalPayments) {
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

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long rulePeriod;

        private BigDecimal ruleTotalAmount;

        private BigDecimal ruleSingleAmount;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long ruleTotalPayments;
}
