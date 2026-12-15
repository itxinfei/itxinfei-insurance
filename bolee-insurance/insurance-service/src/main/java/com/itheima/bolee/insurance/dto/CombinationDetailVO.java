package com.itheima.bolee.insurance.dto;

import com.itheima.bolee.framework.commons.dto.basic.BaseVO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * CombinationDetailVO
 *
 * @author: wgl
 * @describe: 保险方案详情对象
 * @date: 2022/12/28 10:10
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CombinationDetailVO extends BaseVO {

        private CombinationVO combination;

        private List<InsuranceVO> insuranceList;

        private Map<String,InsurancePlanVO> plans;

        private Map<String,List<PlanSafeguardVO>> safes;

        private String totalMoney;
}
