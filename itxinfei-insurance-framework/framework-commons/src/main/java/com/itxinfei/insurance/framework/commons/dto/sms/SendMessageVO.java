package com.itxinfei.insurance.framework.commons.dto.sms;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Set;

/**
 * @ClassName SendMessageVO.java
 * @Description 短信发送Vo
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode
public class SendMessageVO implements Serializable {

        String templateNo;

        String sginNo;

        String loadBalancerType;

        Set<String> mobiles;

        LinkedHashMap<String, String> templateParam;

    @Builder
    public SendMessageVO(String templateNo, String sginNo, String loadBalancerType, Set<String> mobiles, LinkedHashMap<String, String> templateParam) {
        this.templateNo = templateNo;
        this.sginNo = sginNo;
        this.loadBalancerType = loadBalancerType;
        this.mobiles = mobiles;
        this.templateParam = templateParam;
    }
}
