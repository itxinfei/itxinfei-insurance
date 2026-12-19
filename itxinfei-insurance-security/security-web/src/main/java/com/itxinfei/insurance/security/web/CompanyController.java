package com.itxinfei.insurance.security.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.dto.basic.TreeVO;
import com.itxinfei.insurance.framework.commons.dto.security.CompanyVO;
import com.itxinfei.insurance.framework.commons.enums.security.CompanyEnum;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.security.service.ICompanyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：企业前端控制器
 */
@Slf4j
@RestController
@RequestMapping("company")
public class CompanyController {

    @Autowired
    ICompanyService companyService;

    /***
     * @description 多条件查询企业分页列表
     * @param companyVO 企业Vo查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<CompanyVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            public ResponseResult<Page<CompanyVO>> findCompanyVOPage(
                                    @RequestBody CompanyVO companyVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<CompanyVO> companyVOPage = companyService.findCompanyPage(companyVO, pageNum, pageSize);
        return ResponseResultBuild.build(CompanyEnum.SUCCEED,companyVOPage);
    }

    /**
     * @Description 保存企业
     * @param companyVO 企业Vo对象
     * @return CompanyVO
     */
    @PutMapping
            public ResponseResult<CompanyVO> createCompany(@RequestBody CompanyVO companyVO) {
        CompanyVO companyVOResult = companyService.createCompany(companyVO);
        return ResponseResultBuild.build(CompanyEnum.SUCCEED,companyVOResult);
    }

    /**
     * @Description 修改企业
     * @param companyVO 企业Vo对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
            public ResponseResult<Boolean> updateCompany(@RequestBody CompanyVO companyVO) {
        Boolean flag = companyService.updateCompany(companyVO);
        return ResponseResultBuild.build(CompanyEnum.SUCCEED,flag);
    }

    /***
     * @description 多条件查询企业列表
     * @param companyVO 企业Vo对象
     * @return List<CompanyVO>
     */
    @PostMapping("list")
            public ResponseResult<List<CompanyVO>> companyList(@RequestBody CompanyVO companyVO) {
        List<CompanyVO> companyVOList = companyService.findCompanyList(companyVO);
        return ResponseResultBuild.build(CompanyEnum.SUCCEED,companyVOList);
    }

}
