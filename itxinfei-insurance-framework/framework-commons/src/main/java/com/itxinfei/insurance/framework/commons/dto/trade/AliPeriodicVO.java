package com.itxinfei.insurance.framework.commons.dto.trade;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @ClassName AliAppPeriodic.java
 * @Description 阿里APP周期扣款参数对象
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode
public class AliPeriodicVO implements Serializable {

    @Builder
    public AliPeriodicVO(String agreementNo,String contractNo, String externalAgreementNo, String signScene, String signNotifyUrl, String rulePeriodType, String rulePeriod, String ruleExecuteTime, String ruleTotalAmount, String ruleSingleAmount, String ruleTotalPayments, String accessChannel) {
        this.contractNo = contractNo;
        this.externalAgreementNo = externalAgreementNo;
        this.agreementNo = agreementNo;
        this.signScene = signScene;
        this.signNotifyUrl = signNotifyUrl;
        this.rulePeriodType = rulePeriodType;
        this.rulePeriod = rulePeriod;
        this.ruleExecuteTime = ruleExecuteTime;
        this.ruleTotalAmount = ruleTotalAmount;
        this.ruleSingleAmount = ruleSingleAmount;
        this.ruleTotalPayments = ruleTotalPayments;
        this.accessChannel = accessChannel;
    }

        private String contractNo;

        private String externalAgreementNo;

        private String agreementNo;

        private String signScene;

        private String signNotifyUrl;

        private String rulePeriodType;

        private String rulePeriod;

        private String ruleExecuteTime;

        private String ruleTotalAmount;

        private String ruleSingleAmount;

        private String ruleTotalPayments;

        private String accessChannel;
}
