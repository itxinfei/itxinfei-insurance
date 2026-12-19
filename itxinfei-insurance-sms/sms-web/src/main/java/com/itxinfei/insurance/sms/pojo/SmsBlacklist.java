package com.itxinfei.insurance.sms.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @Description：黑名单表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_sms_blacklist")
public class SmsBlacklist extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public SmsBlacklist(Long id, String dataState, String mobile,String companyNo) {
        super(id, dataState);
        this.mobile = mobile;
        this.companyNo = companyNo;
    }

        private String mobile;

        private String companyNo;

}
