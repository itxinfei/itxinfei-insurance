package com.itxinfei.insurance.sms.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @Description：短信签名
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_sms_sign")
public class SmsSign extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public SmsSign(Long id, String dataState, String channelLabel, String signName, String signCode, String signType,
                   String documentType, String international, String signPurpose, String remark, String acceptStatus,
                   String acceptMsg, String auditStatus, String auditMsg, String signNo,String companyNo) {
        super(id, dataState);
        this.channelLabel = channelLabel;
        this.signName = signName;
        this.signCode = signCode;
        this.signType = signType;
        this.documentType = documentType;
        this.international = international;
        this.signPurpose = signPurpose;
        this.remark = remark;
        this.acceptStatus = acceptStatus;
        this.acceptMsg = acceptMsg;
        this.auditStatus = auditStatus;
        this.auditMsg = auditMsg;
        this.signNo = signNo;
        this.companyNo = companyNo;
    }

        private String channelLabel;

        private String signName;

        private String signCode;

        private String signType;

        private String documentType;

        private String international;

        private String signPurpose;

        private String remark;

        private String acceptStatus;

        private String acceptMsg;

        private String auditStatus;

        private String auditMsg;

        private String signNo;

        private String companyNo;

}
