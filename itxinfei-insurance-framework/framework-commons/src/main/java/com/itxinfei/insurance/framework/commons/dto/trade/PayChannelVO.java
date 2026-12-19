package com.itxinfei.insurance.framework.commons.dto.trade;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import com.itxinfei.insurance.framework.commons.dto.basic.OtherConfigVO;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * @ClassName PayChannelVO.java
 * @Description 支付通道
 */
@Data
@NoArgsConstructor
public class PayChannelVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public PayChannelVO(Long id, String dataState, String channelName, String channelLabel, String domain, String appId, String publicKey, String merchantPrivateKey, String otherConfig, String encryptKey, String remark, List<OtherConfigVO> otherConfigs, String companyNo, String notifyUrl) {
        super(id, dataState);
        this.channelName = channelName;
        this.channelLabel = channelLabel;
        this.domain = domain;
        this.appId = appId;
        this.publicKey = publicKey;
        this.merchantPrivateKey = merchantPrivateKey;
        this.otherConfig = otherConfig;
        this.encryptKey = encryptKey;
        this.remark = remark;
        this.otherConfigs = otherConfigs;
        this.companyNo = companyNo;
        this.notifyUrl = notifyUrl;
    }

        private String channelName;

        private String channelLabel;

        private String domain;

        private String appId;

        private String publicKey;

        private String merchantPrivateKey;

        private String otherConfig;

        private String encryptKey;

        private String remark;

        private List<OtherConfigVO> otherConfigs;

        private String companyNo;

        private String notifyUrl;

}
