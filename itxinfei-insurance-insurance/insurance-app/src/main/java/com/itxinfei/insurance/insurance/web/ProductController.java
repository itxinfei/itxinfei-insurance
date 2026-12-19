package com.itxinfei.insurance.insurance.web;

import cn.hutool.core.collection.CollectionUtil;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.constant.basic.SuperConstant;
import com.itxinfei.insurance.framework.commons.constant.category.CategoryConstant;
import com.itxinfei.insurance.framework.commons.dto.basic.TreeVO;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.insurance.constant.InsuranceConstant;
import com.itxinfei.insurance.insurance.dto.*;
import com.itxinfei.insurance.insurance.pojo.WarrantyOrder;
import com.itxinfei.insurance.insurance.service.ICategoryConditionService;
import com.itxinfei.insurance.insurance.service.ICategoryService;
import com.itxinfei.insurance.insurance.service.IInsuranceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;

/**
 * @ClassName ProductController.java
 * @Description 产品
 */
@Slf4j
@RestController
@RequestMapping("product")
public class ProductController {

    @Autowired
    private ICategoryService categoryService;

    @Autowired
    private ICategoryConditionService categoryConditionService;

    @Autowired
    IInsuranceService insuranceService;

    /**
     * @description 获取产品页面下的分类
     * @return TreeVO<CategoryVO>
     */
        @PostMapping("/find-product-categorys")
    public ResponseResult<TreeVO> findCategoryByType() {
        TreeVO treeVO = categoryService.categoryTreeVO(SuperConstant.ROOT_PARENT_ID, CategoryConstant.PRODUCT_TYPE, null);
        return ResponseResultBuild.successBuild(treeVO);
    }

    /***
     * @description 查询产品分类下筛选项目
     * @param categoryNo
     * @return ResponseResult<List<CategoryConditionVO>>
     */
        @PostMapping("/find-condition/{categoryNo}")
    public ResponseResult<List<CategoryConditionVO>> findConditionByCategoryNo(@PathVariable(name = "categoryNo",required = false)String categoryNo) {
        return ResponseResultBuild.successBuild(categoryConditionService.findConditionByType(categoryNo));
    }

    /***
     * @description 查询产品列表
     * @param insuranceVO 搜索对象
     * @return ResponseResult<List<InsuranceVO>>
     */
    @PostMapping("find-insurance-product")
        public ResponseResult<List<InsuranceVO>> findInsuranceProduct(@RequestBody InsuranceVO insuranceVO){
        insuranceVO.setInsuranceState(InsuranceConstant.INSURANCE_STATE_0);
        return ResponseResultBuild.successBuild(insuranceService.findList(insuranceVO));
    }

    /***
     * @description 保险产品详情
     * @param insuranceId 保险id
     * @return
     */
    @PostMapping("find-insurance/{insuranceId}")
            public ResponseResult<InsuranceVO> findInsuranceDetails(@PathVariable("insuranceId")String insuranceId){
        InsuranceVO insuranceVO = insuranceService.findById(insuranceId);
        return ResponseResultBuild.successBuild(insuranceVO);
    }

}
