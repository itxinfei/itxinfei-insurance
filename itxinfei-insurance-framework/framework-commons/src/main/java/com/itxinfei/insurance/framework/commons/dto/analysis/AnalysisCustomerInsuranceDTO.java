package com.itxinfei.insurance.framework.commons.dto.analysis;

import lombok.Data;

/**
 * AnalysisCustomerInsuranceDTO
 *
 * @describe: 统计每日客户保险数量数据传输对象
 * @date: 2022/12/28 10:10
 */
@Data
public class AnalysisCustomerInsuranceDTO {

        private Long money;

        private Long insuranceNums;

}
