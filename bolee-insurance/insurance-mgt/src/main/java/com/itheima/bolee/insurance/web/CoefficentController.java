package com.itheima.bolee.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.bolee.framework.commons.basic.ResponseResult;
import com.itheima.bolee.framework.commons.enums.security.DeptEnum;
import com.itheima.bolee.framework.commons.utils.ResponseResultBuild;
import com.itheima.bolee.insurance.dto.CoefficentVO;
import com.itheima.bolee.insurance.dto.CoefficentVO;
import com.itheima.bolee.insurance.service.ICoefficentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：系数项响应接口
 */
@Slf4j
@RestController
@RequestMapping("coefficent")
public class CoefficentController {

    @Autowired
    ICoefficentService coefficentService;

    /***
     * @description 多条件查询系数项分页
     * @param coefficentVO 系数项VO查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<CoefficentVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            @ApiOperationSupport(includeParameters = {"coefficentVO.dataState","coefficentVO.coefficentKey","coefficentVO.coefficentKeyName","coefficentVO.coefficentVal","coefficentVO.sortNo","coefficentVO.remake","coefficentVO.coefficentType"})
    public ResponseResult<Page<CoefficentVO>> findCoefficentVOPage(
                                    @RequestBody CoefficentVO coefficentVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<CoefficentVO> coefficentVOPage = coefficentService.findPage(coefficentVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(coefficentVOPage);
    }

    /**
     * @Description 保存系数项
     * @param coefficentVO 系数项VO对象
     * @return CoefficentVO
     */
    @PutMapping
            @ApiOperationSupport(includeParameters = {"coefficentVO.dataState","coefficentVO.coefficentKey","coefficentVO.coefficentKeyName","coefficentVO.coefficentVal","coefficentVO.sortNo","coefficentVO.remake","coefficentVO.coefficentType"})
    public ResponseResult<CoefficentVO> createCoefficent(@RequestBody CoefficentVO coefficentVO) {
        CoefficentVO coefficentVOResult = coefficentService.save(coefficentVO);
        return ResponseResultBuild.successBuild(coefficentVOResult);
    }

    /**
     * @Description 修改系数项
     * @param coefficentVO 系数项VO对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
            @ApiOperationSupport(includeParameters = {"coefficentVO.id","coefficentVO.dataState","coefficentVO.coefficentKey","coefficentVO.coefficentKeyName","coefficentVO.coefficentVal","coefficentVO.sortNo","coefficentVO.remake","coefficentVO.coefficentType"})
    public ResponseResult<Boolean> updateCoefficent(@RequestBody CoefficentVO coefficentVO) {
        Boolean flag = coefficentService.update(coefficentVO);
        return ResponseResultBuild.successBuild(flag);
    }

    /**
     * @Description 删除系数项
     * @param coefficentVO 刪除条件：checkedIds 不可为空
     * @return
     */
    @DeleteMapping
            @ApiOperationSupport(includeParameters = {"coefficentVO.checkedIds"})
    public ResponseResult<Boolean> deleteCoefficent(@RequestBody CoefficentVO coefficentVO) {
        Boolean flag = coefficentService.delete(coefficentVO.getCheckedIds());
        return ResponseResultBuild.successBuild(flag);
    }

    /***
     * @description 多条件查询系数项列表
     * @param coefficentVO 系数项VO对象
     * @return List<CoefficentVO>
     */
    @PostMapping("list")
            @ApiOperationSupport(includeParameters = {"coefficentVO.dataState","coefficentVO.coefficentKey","coefficentVO.coefficentKeyName","coefficentVO.coefficentVal","coefficentVO.sortNo","coefficentVO.remake","coefficentVO.coefficentType"})
    public ResponseResult<List<CoefficentVO>> coefficentList(@RequestBody CoefficentVO coefficentVO) {
        List<CoefficentVO> coefficentVOList = coefficentService.findList(coefficentVO);
        return ResponseResultBuild.successBuild(coefficentVOList);
    }

    /***
     * @description 系数项key查询CoefficentVO
     * @param coefficentKey 系数项key
     * @return CoefficentVO
     */
    @PostMapping("coefficent-key/{coefficentKey}")
            public ResponseResult<CoefficentVO> findByCoefficentKey(@PathVariable("coefficentKey") String coefficentKey) {
        CoefficentVO coefficentVO = coefficentService.findByCoefficentKey(coefficentKey);
        return ResponseResultBuild.successBuild(coefficentVO);
    }
}
