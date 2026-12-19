package com.itxinfei.insurance.insurance.service;

import com.itxinfei.insurance.insurance.dto.CustomerRelationVO;
import com.itxinfei.insurance.insurance.dto.DoInsureVo;
import com.itxinfei.insurance.insurance.dto.InsureProcessVO;
import com.itxinfei.insurance.insurance.dto.WorryFreeCustomerInfoVO;
import com.itxinfei.insurance.insurance.rule.AccessRuleDTO;
import com.itxinfei.insurance.insurance.rule.advice.AdviceHealthDTO;

/**
 * IRuleService
 *
 * @describe: 规则引擎service
 * @date: 2022/12/28 10:10
 */
public interface IRuleService {

    /**
     * 省心配规则
     * @param customerInfoVO
     */
    WorryFreeCustomerInfoVO worryFreePairing(WorryFreeCustomerInfoVO customerInfoVO);

    void testRule(String id);

    void testRuleTable(String id);

    /**
     * 保险初筛
     * @param adviceHealthDTO
     * @return
     */
    AdviceHealthDTO submitQuestionChoose(AdviceHealthDTO adviceHealthDTO);

    /**
     * 设置基本属性
     * @param worryFreeCustomerInfoVO
     */
    void buildBaseParams(WorryFreeCustomerInfoVO worryFreeCustomerInfoVO);
}
