package com.itxinfei.insurance.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.insurance.dto.InsuranceVO;
import com.itxinfei.insurance.insurance.service.IInsuranceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：保险产品响应接口
 */
@Slf4j
@RestController
@RequestMapping("insurance")
public class InsuranceController {

    @Autowired
    IInsuranceService insuranceService;

    /***
     * @description 多条件查询保险产品分页
     * @param insuranceVO 保险产品VO查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<InsuranceVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
    public ResponseResult<Page<InsuranceVO>> findInsuranceVOPage(
                                    @RequestBody InsuranceVO insuranceVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<InsuranceVO> insuranceVOPage = insuranceService.findPage(insuranceVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(insuranceVOPage);
    }

    /**
     * @Description 保存保险产品
     * @param insuranceVO 保险产品VO对象
     * @return InsuranceVO
     */
    @PutMapping
    public ResponseResult<InsuranceVO> createInsurance(@RequestBody InsuranceVO insuranceVO) {
        InsuranceVO insuranceVOResult = insuranceService.save(insuranceVO);
        return ResponseResultBuild.successBuild(insuranceVOResult);
    }

    /**
     * @Description 修改保险产品
     * @param insuranceVO 保险产品VO对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
    public ResponseResult<Boolean> updateInsurance(@RequestBody InsuranceVO insuranceVO) {
        Boolean flag = insuranceService.update(insuranceVO);
        return ResponseResultBuild.successBuild(flag);
    }

    /***
     * @description 多条件查询保险产品列表
     * @param insuranceVO 保险产品VO对象
     * @return List<InsuranceVO>
     */
    @PostMapping("list")
    public ResponseResult<List<InsuranceVO>> insuranceList(@RequestBody InsuranceVO insuranceVO) {
        List<InsuranceVO> insuranceVOList = insuranceService.findList(insuranceVO);
        return ResponseResultBuild.successBuild(insuranceVOList);
    }

    /***
     * @description 保险产品详情
     * @param insuranceId 保险id
     * @return
     */
    @PostMapping("insurance/{insuranceId}")
            public ResponseResult<InsuranceVO> findInsuranceDetails(@PathVariable("insuranceId")String insuranceId){
        InsuranceVO insuranceVO = insuranceService.findById(insuranceId);
        return ResponseResultBuild.successBuild(insuranceVO);
    }

}
