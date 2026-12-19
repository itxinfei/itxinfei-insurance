package com.itxinfei.insurance.sms.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @Description：模板表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_sms_template")
public class SmsTemplate extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public SmsTemplate(Long id, String dataState, String channelLabel, String templateName, String smsType,
                       String templateNo, String templateCode, String content, String otherConfig,
                       String international, String remark, String acceptStatus, String acceptMsg,
                       String auditStatus, String auditMsg,String companyNo) {
        super(id, dataState);
        this.channelLabel = channelLabel;
        this.templateName = templateName;
        this.smsType = smsType;
        this.templateNo = templateNo;
        this.templateCode = templateCode;
        this.content = content;
        this.otherConfig = otherConfig;
        this.international = international;
        this.remark = remark;
        this.acceptStatus = acceptStatus;
        this.acceptMsg = acceptMsg;
        this.auditStatus = auditStatus;
        this.auditMsg = auditMsg;
        this.companyNo = companyNo;
    }

        private String channelLabel;

        private String templateName;

        private String smsType;

        private String templateNo;

        private String templateCode;

        private String content;

        private String otherConfig;

        private String international;

        private String remark;

        private String acceptStatus;

        private String acceptMsg;

        private String auditStatus;

        private String auditMsg;

        private String companyNo;
}
