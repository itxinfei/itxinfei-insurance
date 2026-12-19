package com.itxinfei.insurance.insurance.web;

import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.insurance.dto.InsuranceConditionVO;
import com.itxinfei.insurance.insurance.service.IInsuranceConditionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：保险筛选项响应接口
 */
@Slf4j
@RestController
@RequestMapping("insurance-condition")
public class InsuranceConditionController {

    @Autowired
    IInsuranceConditionService insuranceConditionService;

    /**
     * @Description 保存保险筛选项
     * @param insuranceConditionListVOs 保险筛选项VO对象
     * @return InsuranceConditionVO
     */
    @PutMapping
            public ResponseResult<Boolean> createInsuranceCondition(@RequestBody List<InsuranceConditionVO> insuranceConditionListVOs) {
        Boolean flag = insuranceConditionService.save(insuranceConditionListVOs);
        return ResponseResultBuild.successBuild(flag);
    }

    /**
     * @Description 修改保险筛选项
     * @param insuranceConditionListVOs 保险筛选项VO对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
            public ResponseResult<Boolean> updateInsuranceCondition(@RequestBody List<InsuranceConditionVO> insuranceConditionListVOs) {
        Boolean flag = insuranceConditionService.update(insuranceConditionListVOs);
        return ResponseResultBuild.successBuild(flag);
    }

    /***
     * @description 多条件查询保险筛选项列表
     * @param insuranceConditionVO 保险筛选项VO对象
     * @return List<InsuranceConditionVO>
     */
    @PostMapping("list")
            public ResponseResult<List<InsuranceConditionVO>> insuranceConditionList(@RequestBody InsuranceConditionVO insuranceConditionVO) {
        List<InsuranceConditionVO> insuranceConditionVOList = insuranceConditionService.findList(insuranceConditionVO);
        return ResponseResultBuild.successBuild(insuranceConditionVOList);
    }

}
