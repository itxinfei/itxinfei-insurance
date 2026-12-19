package com.itxinfei.insurance.framework.commons.dto.sms;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @Description：发送记录表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class SmsSendRecordVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public SmsSendRecordVO(Long id, String dataState, String channelName, String channelLabel, Long templateId, String templateNo, String templateCode, String templateType, String signCode, String signName, String mobile, String sendContent, String sendStatus, String sendMsg, String acceptStatus, String acceptMsg, String serialNo, String templateParams, String companyNo) {
        super(id, dataState);
        this.channelName = channelName;
        this.channelLabel = channelLabel;
        this.templateId = templateId;
        this.templateNo = templateNo;
        this.templateCode = templateCode;
        this.templateType = templateType;
        this.signCode = signCode;
        this.signName = signName;
        this.mobile = mobile;
        this.sendContent = sendContent;
        this.sendStatus = sendStatus;
        this.sendMsg = sendMsg;
        this.acceptStatus = acceptStatus;
        this.acceptMsg = acceptMsg;
        this.serialNo = serialNo;
        this.templateParams = templateParams;
        this.companyNo = companyNo;
    }

        private String channelName;

        private String channelLabel;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long templateId;

        private String templateNo;

        private String templateCode;

        private String templateType;

        private String signCode;

        private String signName;

        private String mobile;

        private String sendContent;

        private String sendStatus;

        private String sendMsg;

        private String acceptStatus;

        private String acceptMsg;

        private String serialNo;

        private String templateParams;

        private String companyNo;

}
