package com.itheima.bolee.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.bolee.framework.commons.basic.ResponseResult;
import com.itheima.bolee.framework.commons.utils.ResponseResultBuild;
import com.itheima.bolee.insurance.dto.CategoryVO;
import com.itheima.bolee.insurance.dto.SaleTopInsuranceVO;
import com.itheima.bolee.insurance.service.ICategoryService;
import com.itheima.bolee.insurance.service.ISaleTopInsuranceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：响应接口
 */
@Slf4j
@RestController
@RequestMapping("sale-top-insurance")
public class SaleTopInsuranceController {

    @Autowired
    ISaleTopInsuranceService saleTopInsuranceService;

    @Autowired
    ICategoryService categoryService;

    /***
     * @description 多条件查询分页
     * @param saleTopInsuranceVO VO查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<SaleTopInsuranceVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            @ApiOperationSupport(includeParameters = {"saleTopInsuranceVO.checkRule","saleTopInsuranceVO.insuranceId","saleTopInsuranceVO.insuranceName","saleTopInsuranceVO.insuranceDetail","saleTopInsuranceVO.comment","saleTopInsuranceVO.remake","saleTopInsuranceVO.categoryNo","saleTopInsuranceVO.companyNo"})
    public ResponseResult<Page<SaleTopInsuranceVO>> findSaleTopInsuranceVOPage(
                                    @RequestBody SaleTopInsuranceVO saleTopInsuranceVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<SaleTopInsuranceVO> saleTopInsuranceVOPage = saleTopInsuranceService.findPage(saleTopInsuranceVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(saleTopInsuranceVOPage);
    }

    /**
     * @Description 保存
     * @param saleTopInsuranceVO VO对象
     * @return SaleTopInsuranceVO
     */
    @PutMapping
            @ApiOperationSupport(includeParameters = {"saleTopInsuranceVO.dataState","saleTopInsuranceVO.checkRule","saleTopInsuranceVO.insuranceId","saleTopInsuranceVO.insuranceName","saleTopInsuranceVO.insuranceDetail","saleTopInsuranceVO.comment","saleTopInsuranceVO.remake","saleTopInsuranceVO.categoryNo","saleTopInsuranceVO.companyNo"})
    public ResponseResult<SaleTopInsuranceVO> createSaleTopInsurance(@RequestBody SaleTopInsuranceVO saleTopInsuranceVO) {
        SaleTopInsuranceVO saleTopInsuranceVOResult = saleTopInsuranceService.save(saleTopInsuranceVO);
        return ResponseResultBuild.successBuild(saleTopInsuranceVOResult);
    }

    /**
     * @Description 修改
     * @param saleTopInsuranceVO VO对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
            @ApiOperationSupport(includeParameters = {"saleTopInsuranceVO.id","saleTopInsuranceVO.dataState","saleTopInsuranceVO.checkRule","saleTopInsuranceVO.insuranceId","saleTopInsuranceVO.insuranceName","saleTopInsuranceVO.insuranceDetail","saleTopInsuranceVO.comment","saleTopInsuranceVO.remake","saleTopInsuranceVO.categoryNo","saleTopInsuranceVO.companyNo"})
    public ResponseResult<Boolean> updateSaleTopInsurance(@RequestBody SaleTopInsuranceVO saleTopInsuranceVO) {
        Boolean flag = saleTopInsuranceService.update(saleTopInsuranceVO);
        return ResponseResultBuild.successBuild(flag);
    }

    /**
     * @Description 删除
     * @param saleTopInsuranceVO 刪除条件：checkedIds 不可为空
     * @return
     */
    @DeleteMapping
            @ApiOperationSupport(includeParameters = {"saleTopInsuranceVO.checkedIds"})
    public ResponseResult<Boolean> deleteSaleTopInsurance(@RequestBody SaleTopInsuranceVO saleTopInsuranceVO) {
        Boolean flag = saleTopInsuranceService.delete(saleTopInsuranceVO.getCheckedIds());
        return ResponseResultBuild.successBuild(flag);
    }

    /***
     * @description 多条件查询列表
     * @param saleTopInsuranceVO VO对象
     * @return List<SaleTopInsuranceVO>
     */
    @PostMapping("list")
            @ApiOperationSupport(includeParameters = {"saleTopInsuranceVO.checkRule","saleTopInsuranceVO.insuranceId","saleTopInsuranceVO.insuranceName","saleTopInsuranceVO.insuranceDetail","saleTopInsuranceVO.comment","saleTopInsuranceVO.remake","saleTopInsuranceVO.categoryNo","saleTopInsuranceVO.companyNo"})
    public ResponseResult<List<SaleTopInsuranceVO>> saleTopInsuranceList(@RequestBody SaleTopInsuranceVO saleTopInsuranceVO) {
        List<SaleTopInsuranceVO> saleTopInsuranceVOList = saleTopInsuranceService.findList(saleTopInsuranceVO);
        return ResponseResultBuild.successBuild(saleTopInsuranceVOList);
    }

    /***
     * @description 人种榜/险种榜分类
     * @return List<CategoryVO>
     */
    @PostMapping("category-check-rule/{type}")
        public ResponseResult<List<CategoryVO>> categoryCheckRule(@PathVariable("type")String type) {
        List<CategoryVO> res = categoryService.categoryCheckRule(type);
        return ResponseResultBuild.successBuild(res);
    }
}
