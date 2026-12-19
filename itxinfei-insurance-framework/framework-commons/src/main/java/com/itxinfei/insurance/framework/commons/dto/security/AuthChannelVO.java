package com.itxinfei.insurance.framework.commons.dto.security;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import com.itxinfei.insurance.framework.commons.dto.basic.OtherConfigVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @ClassName Channel.java
 * @Description TODO
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class AuthChannelVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public AuthChannelVO(String domain,Long id, String dataState, String channelName, String channelLabel, String appId, String appSecret, String otherConfig, String companyNo, String notifyUrl) {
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

        private String domain;

        private String companyNo;

        private String notifyUrl;

        private List<OtherConfigVO> otherConfigVOs;

}
