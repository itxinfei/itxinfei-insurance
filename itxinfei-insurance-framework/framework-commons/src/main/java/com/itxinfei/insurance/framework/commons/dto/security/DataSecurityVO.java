package com.itxinfei.insurance.framework.commons.dto.security;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * @ClassName DataSecurity.java
 * @Description TODO
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode
public class DataSecurityVO implements Serializable {

    private static final long serialVersionUID = 1L;

        private Boolean youselfData;

        private List<String> deptNos;

    @Builder
    public DataSecurityVO(Boolean youselfData, List<String> deptNos) {
        this.youselfData = youselfData;
        this.deptNos = deptNos;
    }
}
