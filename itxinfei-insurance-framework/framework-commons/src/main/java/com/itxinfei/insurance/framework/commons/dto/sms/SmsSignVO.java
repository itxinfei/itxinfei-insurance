package com.itxinfei.insurance.framework.commons.dto.sms;

import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import com.itxinfei.insurance.framework.commons.dto.file.FileVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.LinkedList;

/**
 * @Description：
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class SmsSignVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public SmsSignVO(Long id, String dataState, String channelLabel, String signName, String signCode, String signType,
                      String documentType, String international, String signPurpose, String proofImage,
                      String proofType, String remark, String acceptStatus, String acceptMsg, String auditStatus,
                      String auditMsg, String signNo, LinkedList<ProofVO> proofVos, LinkedList<FileVO> fileVOs,String companyNo) {
        super(id, dataState);
        this.channelLabel = channelLabel;
        this.signName = signName;
        this.signCode = signCode;
        this.signType = signType;
        this.documentType = documentType;
        this.international = international;
        this.signPurpose = signPurpose;
        this.proofImage = proofImage;
        this.proofType = proofType;
        this.remark = remark;
        this.acceptStatus = acceptStatus;
        this.acceptMsg = acceptMsg;
        this.auditStatus = auditStatus;
        this.auditMsg = auditMsg;
        this.signNo = signNo;
        this.proofVos = proofVos;
        this.fileVOs = fileVOs;
        this.companyNo = companyNo;
    }

        private String channelLabel;

        private String signName;

        private String signCode;

        private String signType;

        private String documentType;

        private String international;

        private String signPurpose;

        private String proofImage;

        private String proofType;

        private String remark;

        private String acceptStatus;

        private String acceptMsg;

        private String auditStatus;

        private String auditMsg;

        private String signNo;

        private LinkedList<ProofVO> proofVos;

        private LinkedList<FileVO> fileVOs;

        private String companyNo;
}
