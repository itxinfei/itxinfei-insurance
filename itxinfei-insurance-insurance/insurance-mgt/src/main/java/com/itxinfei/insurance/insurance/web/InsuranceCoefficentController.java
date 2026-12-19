package com.itxinfei.insurance.insurance.web;

import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.insurance.dto.InsuranceCoefficentVO;
import com.itxinfei.insurance.insurance.service.IInsuranceCoefficentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：保险系数项响应接口
 */
@Slf4j
@RestController
@RequestMapping("insurance-coefficent")
public class InsuranceCoefficentController {

    @Autowired
    IInsuranceCoefficentService insuranceCoefficentService;

    /**
     * @Description 保存保险系数项
     * @param insuranceCoefficentVOs 保险系数项VO对象
     * @return Boolean 是否修改成功
     */
    @PutMapping
            public ResponseResult<Boolean> createInsuranceCoefficent(@RequestBody List<InsuranceCoefficentVO> insuranceCoefficentVOs) {
        Boolean flag = insuranceCoefficentService.save(insuranceCoefficentVOs);
        return ResponseResultBuild.successBuild(flag);
    }

    /**
     * @Description 修改保险系数项
     * @param insuranceCoefficentVOs 保险系数项VO对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
            public ResponseResult<Boolean> updateInsuranceCoefficent(@RequestBody List<InsuranceCoefficentVO> insuranceCoefficentVOs) {
        Boolean flag = insuranceCoefficentService.update(insuranceCoefficentVOs);
        return ResponseResultBuild.successBuild(flag);
    }

    /***
     * @description 多条件查询保险系数项列表
     * @param insuranceCoefficentVO 保险系数项VO对象
     * @return List<InsuranceCoefficentVO>
     */
    @PostMapping("list")
    public ResponseResult<List<InsuranceCoefficentVO>> insuranceCoefficentList(@RequestBody InsuranceCoefficentVO insuranceCoefficentVO) {
        List<InsuranceCoefficentVO> insuranceCoefficentVOList = insuranceCoefficentService.findList(insuranceCoefficentVO);
        return ResponseResultBuild.successBuild(insuranceCoefficentVOList);
    }

}
