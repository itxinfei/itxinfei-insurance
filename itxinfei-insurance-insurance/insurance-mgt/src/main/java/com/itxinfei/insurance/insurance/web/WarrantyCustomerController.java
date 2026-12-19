package com.itxinfei.insurance.insurance.web;

import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.insurance.dto.WarrantyApplicantVO;
import com.itxinfei.insurance.insurance.pojo.WarrantyInsured;
import com.itxinfei.insurance.insurance.service.IWarrantyCustomerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Description：保险客户响应接口
 */
@Slf4j
@RestController
@RequestMapping("warranty-customer")
public class WarrantyCustomerController {

    @Autowired
    IWarrantyCustomerService warrantyCustomerService;

    /**
     * @param warrantyNo 保单号
     * @return CustomerInfoVO
     * @Description 按保单号查询投保人信息
     */
    @PostMapping("/warranty-applicant/{warrantyNo}")
            public ResponseResult<WarrantyApplicantVO> findWarrantyApplicant(@PathVariable("warrantyNo") String warrantyNo) {
        WarrantyApplicantVO warrantyApplicant = warrantyCustomerService.findWarrantyApplicant(warrantyNo);
        return ResponseResultBuild.successBuild(warrantyApplicant);
    }

    /**
     * @param warrantyNo 身份证
     * @return CustomerInfoVO
     * @Description 按保单号查询被投保人信息
     */
    @PostMapping("/warranty-insured/{warrantyNo}")
            public ResponseResult<List<WarrantyInsured>> findWarrantyInsured(@PathVariable("warrantyNo") String warrantyNo) {
        List<WarrantyInsured> warrantyInsureds = warrantyCustomerService.findWarrantyInsured(warrantyNo);
        return ResponseResultBuild.successBuild(warrantyInsureds);
    }
}