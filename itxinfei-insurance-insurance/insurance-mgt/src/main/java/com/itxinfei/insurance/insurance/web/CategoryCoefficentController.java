package com.itxinfei.insurance.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.insurance.dto.CategoryCoefficentVO;
import com.itxinfei.insurance.insurance.service.ICategoryCoefficentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：分类系数项响应接口
 */
@Slf4j
@RestController
@RequestMapping("category-coefficent")
public class CategoryCoefficentController {

    @Autowired
    ICategoryCoefficentService categoryCoefficentService;

    /***
     * @description 多条件查询分类系数项列表
     * @param categoryCoefficentVO 分类系数项VO对象
     * @return List<CategoryCoefficentVO>
     */
    @PostMapping("list")
    public ResponseResult<List<CategoryCoefficentVO>> categoryCoefficentList(@RequestBody CategoryCoefficentVO categoryCoefficentVO) {
        List<CategoryCoefficentVO> categoryCoefficentVOList = categoryCoefficentService.findList(categoryCoefficentVO);
        return ResponseResultBuild.successBuild(categoryCoefficentVOList);
    }

}
