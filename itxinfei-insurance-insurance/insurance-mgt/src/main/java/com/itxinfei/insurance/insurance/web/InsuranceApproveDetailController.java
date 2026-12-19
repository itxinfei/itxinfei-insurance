package com.itxinfei.insurance.insurance.web;

import com.itxinfei.insurance.insurance.enums.InsuranceApproveDetailEnum;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import org.springframework.web.bind.annotation.RequestMapping;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.insurance.dto.InsuranceApproveDetailVO;
import com.itxinfei.insurance.insurance.service.IInsuranceApproveDetailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;

/**
 * @Description：保批信息响应接口
 */
@Slf4j
@RestController
@RequestMapping("insurance-approve-detail")
public class InsuranceApproveDetailController {

    @Autowired
    IInsuranceApproveDetailService insuranceApproveDetailService;

    /***
     * @description 多条件查询保批信息分页
     * @param insuranceApproveDetailVO 保批信息VO查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<InsuranceApproveDetailVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
    public ResponseResult<Page<InsuranceApproveDetailVO>> findInsuranceApproveDetailVOPage(
                                    @RequestBody InsuranceApproveDetailVO insuranceApproveDetailVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<InsuranceApproveDetailVO> insuranceApproveDetailVOPage = insuranceApproveDetailService.findPage(insuranceApproveDetailVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(insuranceApproveDetailVOPage);
    }

    /**
     * @Description 保存保批信息
     * @param insuranceApproveDetailVO 保批信息VO对象
     * @return InsuranceApproveDetailVO
     */
    @PutMapping
    public ResponseResult<InsuranceApproveDetailVO> createInsuranceApproveDetail(@RequestBody InsuranceApproveDetailVO insuranceApproveDetailVO) {
        InsuranceApproveDetailVO insuranceApproveDetailVOResult = insuranceApproveDetailService.save(insuranceApproveDetailVO);
        return ResponseResultBuild.successBuild(insuranceApproveDetailVOResult);
    }

    /**
     * @Description 修改保批信息
     * @param insuranceApproveDetailVO 保批信息VO对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
    public ResponseResult<Boolean> updateInsuranceApproveDetail(@RequestBody InsuranceApproveDetailVO insuranceApproveDetailVO) {
        Boolean flag = insuranceApproveDetailService.update(insuranceApproveDetailVO);
        return ResponseResultBuild.successBuild(flag);
    }

    /**
     * @Description 删除保批信息
     * @param insuranceApproveDetailVO 刪除条件：checkedIds 不可为空
     * @return
     */
    @DeleteMapping
    public ResponseResult<Boolean> deleteInsuranceApproveDetail(@RequestBody InsuranceApproveDetailVO insuranceApproveDetailVO) {
        Boolean flag = insuranceApproveDetailService.delete(insuranceApproveDetailVO.getCheckedIds());
        return ResponseResultBuild.successBuild(flag);
    }

    /***
     * @description 多条件查询保批信息列表
     * @param insuranceApproveDetailVO 保批信息VO对象
     * @return List<InsuranceApproveDetailVO>
     */
    @PostMapping("list")
    public ResponseResult<List<InsuranceApproveDetailVO>> insuranceApproveDetailList(@RequestBody InsuranceApproveDetailVO insuranceApproveDetailVO) {
        List<InsuranceApproveDetailVO> insuranceApproveDetailVOList = insuranceApproveDetailService.findList(insuranceApproveDetailVO);
        return ResponseResultBuild.successBuild(insuranceApproveDetailVOList);
    }
}