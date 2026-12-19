package com.itxinfei.insurance.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.insurance.dto.InsurancePlanVO;
import com.itxinfei.insurance.insurance.dto.InsuranceVO;
import com.itxinfei.insurance.insurance.service.IInsurancePlanService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * @Description：保险方案响应接口
 */
@Slf4j
@RestController
@RequestMapping("insurance-plan")
public class InsurancePlanController {

    @Autowired
    IInsurancePlanService insurancePlanService;

    /**
     * @Description 保存保险方案
     * @param insurancePlanVOs 保险产品方案VO对象列表
     * @return InsurancePlanVO
     */
    @PutMapping
            public ResponseResult<Boolean> createInsurancePlans(@RequestBody List<InsurancePlanVO> insurancePlanVOs) {
        Boolean flag=insurancePlanService.save(insurancePlanVOs);
        return ResponseResultBuild.successBuild(flag);
    }

    /**
     * @Description 修改保险方案
     * @param insurancePlanVOs 保险产品方案VO对象列表
     * @return Boolean 是否修改成功
     */
    @PatchMapping
            public ResponseResult<Boolean> updateInsurancePlan(@RequestBody List<InsurancePlanVO> insurancePlanVOs) {
        Boolean flag = insurancePlanService.update(insurancePlanVOs);
        return ResponseResultBuild.successBuild(true);
    }

    /***
     * @description 多条件查询保险方案列表
     * @param insurancePlanVO 保险方案VO对象
     * @return List<InsurancePlanVO>
     */
    @PostMapping("list")
    public ResponseResult<List<InsurancePlanVO>> insurancePlanList(@RequestBody InsurancePlanVO insurancePlanVO) {
        List<InsurancePlanVO> insurancePlanVOList = insurancePlanService.findList(insurancePlanVO);
        return ResponseResultBuild.successBuild(insurancePlanVOList);
    }

}
