package com.itxinfei.insurance.framework.commons.dto.sms;

import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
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
public class SmsBlacklistVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public SmsBlacklistVO(Long id, String dataState, String mobile,String companyNo) {
        super(id, dataState);
        this.mobile = mobile;
        this.companyNo = companyNo;
    }

        private String mobile;

        private String companyNo;
}
