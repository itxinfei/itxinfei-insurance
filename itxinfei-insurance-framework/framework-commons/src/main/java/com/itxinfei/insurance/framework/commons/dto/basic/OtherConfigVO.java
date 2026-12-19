package com.itxinfei.insurance.framework.commons.dto.basic;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @ClassName OtherConfig.java
 * @Description 扩展配置
 */
@Data
@NoArgsConstructor
public class OtherConfigVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Builder
    public OtherConfigVO(String configKey, String configValue) {
        this.configKey = configKey;
        this.configValue = configValue;
    }

        private String configKey;

        private String configValue;
}
