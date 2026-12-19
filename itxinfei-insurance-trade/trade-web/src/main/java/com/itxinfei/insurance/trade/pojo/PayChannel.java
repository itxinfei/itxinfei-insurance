package com.itxinfei.insurance.trade.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @Description：交易渠道表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_pay_channel")
public class PayChannel extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public PayChannel(Long id, String dataState, String channelName, String channelLabel, String domain, String appId, String publicKey, String merchantPrivateKey, String otherConfig, String encryptKey, String remark, String companyNo, String notifyUrl) {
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

        private String companyNo;

        private String notifyUrl;

}
