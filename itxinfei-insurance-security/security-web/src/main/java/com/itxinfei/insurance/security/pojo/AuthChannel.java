package com.itxinfei.insurance.security.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @ClassName AuthChannel.java
 * @Description 三方授权渠道信息
 */
@Data
@NoArgsConstructor
@TableName("tab_auth_channel")
public class AuthChannel extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public AuthChannel(String domain,Long id, String dataState, String channelName, String channelLabel, String appId, String appSecret, String otherConfig, String companyNo, String notifyUrl) {
        super(id, dataState);
        this.channelName = channelName;
        this.channelLabel = channelLabel;
        this.appId = appId;
        this.appSecret = appSecret;
        this.otherConfig = otherConfig;
        this.companyNo = companyNo;
        this.notifyUrl = notifyUrl;
        this.domain = domain;
    }

        private String channelName;

        private String channelLabel;

        private String appId;

        private String appSecret;

        private String otherConfig;

        private String companyNo;

        private String domain;

        private String notifyUrl;

}
