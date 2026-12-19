package com.itxinfei.insurance.framework.commons.dto.analysis;

import lombok.Data;

/**
 * AnalysisCustomerSexDTO
 *
 * @describe: 统计分析投保分类统计分析
 * @date: 2022/12/28 10:10
 */
@Data
public class AnalysisInsuranceTypeDTO {

        private Integer insuranceTypeId;

        private String insuranceTypeName;

        private Integer insuranceNums;

}