package com.itxinfei.insurance.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.constant.basic.SuperConstant;
import com.itxinfei.insurance.framework.commons.constant.insure.InsureConstant;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.insurance.dto.CombinationInsuranceVO;
import com.itxinfei.insurance.insurance.dto.CombinationVO;
import com.itxinfei.insurance.insurance.dto.CombinationDetailVO;
import com.itxinfei.insurance.insurance.dto.InsuranceVO;
import com.itxinfei.insurance.insurance.service.ICombinationInsuranceService;
import com.itxinfei.insurance.insurance.service.ICombinationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @ClassName IndexController.java
 * @Description 保险方案详情
 */
@Slf4j
@RestController
@RequestMapping("combination-info")
public class CombinationInfoController {

    @Autowired
    private ICombinationInsuranceService combinationService;

    /**
     * 首页保险方案查询
     * @return
     */
    @PostMapping("find-combination-index")
        public ResponseResult<Page<CombinationInsuranceVO>> findCombinationIndex() {
        return ResponseResultBuild.successBuild(combinationService.findPage(CombinationInsuranceVO.builder().dataState(SuperConstant.DATA_STATE_0).build(),0,5));
    }

    /**
     *保险方案详情页-->tab_combination-->tab_combination_insurance-->tab_insurance-->tab_insurance_plan-->tab_plan_safeguard
     */
    @PostMapping("find-combination/{id}")
            public ResponseResult<CombinationInsuranceVO> findCombination(@PathVariable("id") String id) {
        return ResponseResultBuild.successBuild(combinationService.findById(id));
    }
}
