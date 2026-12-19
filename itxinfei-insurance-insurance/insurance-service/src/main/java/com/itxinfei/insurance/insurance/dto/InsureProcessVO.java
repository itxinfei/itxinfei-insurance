package com.itxinfei.insurance.insurance.dto;

import com.itxinfei.insurance.framework.commons.dto.security.CompanyVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * @ClassName InsureProcessVO.java
 * @Description 投保、试算处理对象
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode
public class InsureProcessVO implements Serializable {

        private InsuranceVO insuranceVO;

        private InsurancePlanVO insurancePlanVO;

        private CompanyVO companyVO;

        private List<PlanSafeguardVO> safeguardVOs;

        private List<InsuranceCoefficentVO> coefficents;

    @Builder
    public InsureProcessVO(InsuranceVO insuranceVO, InsurancePlanVO insurancePlanVO, CompanyVO companyVO, List<PlanSafeguardVO> safeguardVOs, List<InsuranceCoefficentVO> coefficents) {
        this.insuranceVO = insuranceVO;
        this.insurancePlanVO = insurancePlanVO;
        this.companyVO = companyVO;
        this.safeguardVOs = safeguardVOs;
        this.coefficents = coefficents;
    }
}
