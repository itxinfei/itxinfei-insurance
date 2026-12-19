package com.itxinfei.insurance.sms.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @Description：短信渠道
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_sms_channel")
public class SmsChannel extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public SmsChannel(Long id, String dataState, String channelName, String channelLabel, String channelType,
                      String domain, String accessKeyId, String accessKeySecret, String otherConfig, String level,
                      String remark,String companyNo) {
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
        this.companyNo = companyNo;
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

        private String companyNo;

}
