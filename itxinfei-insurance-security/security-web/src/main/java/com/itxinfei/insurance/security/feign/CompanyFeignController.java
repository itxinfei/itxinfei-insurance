package com.itxinfei.insurance.security.feign;

import com.itxinfei.insurance.framework.commons.constant.basic.SuperConstant;
import com.itxinfei.insurance.framework.commons.dto.security.CompanyVO;
import com.itxinfei.insurance.framework.commons.dto.security.UserVO;
import com.itxinfei.insurance.security.pojo.Company;
import com.itxinfei.insurance.security.service.ICompanyService;
import com.itxinfei.insurance.security.service.ICustomerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * CompanyFeignController
 *
 * @describe: 系统保险机构租户
 * @date: 2022/12/28 10:10
 */
@RestController
@RequestMapping("company-feign")
@Slf4j
public class CompanyFeignController {

    @Autowired
    ICompanyService companyService;

    /**
     * @Description 按企业编号查询对应的企业信息
     * @param companyNo 企业编号
     * @return
     */
            @PostMapping("find-company/{companyNo}")
    public CompanyVO findCompanyByNo(@PathVariable("companyNo") String companyNo){
        return companyService.findCompanyByNo(companyNo);
    }

    /**
     * @Description 按企业编号列表查询对应的企业信息
     * @param companyNos 企业编号列表
     * @return
     */
        @PostMapping("find-company")
    public List<CompanyVO> findCompanyByNos(@RequestBody List<String> companyNos){
        List<Long> validCompanyNos = new ArrayList<>();
        for (String companyNo : companyNos) {
            validCompanyNos.add(Long.parseLong(companyNo));
        }
        CompanyVO companyVO = CompanyVO.builder().
                checkIds(validCompanyNos.toArray(new Long[0])).
                dataState(SuperConstant.DATA_STATE_0).
                build();
        return companyService.findCompanyList(companyVO);
    }
}
