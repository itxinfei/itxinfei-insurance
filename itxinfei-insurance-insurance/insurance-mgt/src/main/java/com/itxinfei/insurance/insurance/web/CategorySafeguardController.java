package com.itxinfei.insurance.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.insurance.dto.CategorySafeguardVO;
import com.itxinfei.insurance.insurance.service.ICategorySafeguardService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：分类保障项响应接口
 */
@Slf4j
@RestController
@RequestMapping("category-safeguard")
public class CategorySafeguardController {

    @Autowired
    ICategorySafeguardService categorySafeguardService;

    /***
     * @description 多条件查询分类保障项列表
     * @param categorySafeguardVO 分类保障项VO对象
     * @return List<CategorySafeguardVO>
     */
    @PostMapping("list")
    public ResponseResult<List<CategorySafeguardVO>> categorySafeguardList(@RequestBody CategorySafeguardVO categorySafeguardVO) {
        List<CategorySafeguardVO> categorySafeguardVOList = categorySafeguardService.findList(categorySafeguardVO);
        return ResponseResultBuild.successBuild(categorySafeguardVOList);
    }

}
