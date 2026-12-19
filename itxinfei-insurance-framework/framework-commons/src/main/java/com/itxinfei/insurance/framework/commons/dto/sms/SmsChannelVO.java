package com.itxinfei.insurance.framework.commons.dto.sms;

import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import com.itxinfei.insurance.framework.commons.dto.basic.OtherConfigVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @Description 短信渠道
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class SmsChannelVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public SmsChannelVO(Long id, String dataState, String channelName, String channelLabel, String channelType, String domain, String accessKeyId, String accessKeySecret, String otherConfig, String level, String remark, String[] checkedIds, String companyNo, List<OtherConfigVO> otherConfigs) {
        super(id, dataState);
        this.channelName = channelName;
        this.channelLabel = channelLabel;
        this.channelType = channelType;
        this.domain = domain;
        this.accessKeyId = accessKeyId;
        this.accessKeySecret = accessKeySecret;
        this.otherConfig = otherConfig;
        this.level = level;
        this.remark = remark;
        this.checkedIds = checkedIds;
        this.companyNo = companyNo;
        this.otherConfigs = otherConfigs;
    }

        private String channelName;

        private String channelLabel;

        private String channelType;

        private String domain;

        private String accessKeyId;

        private String accessKeySecret;

        private String otherConfig;

        private String level;

        private String remark;

        private String[] checkedIds;

        private String companyNo;

        private List<OtherConfigVO> otherConfigs;

}
