package com.itxinfei.insurance.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.insurance.dto.CategoryConditionVO;
import com.itxinfei.insurance.insurance.service.ICategoryConditionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：分类筛选项响应接口
 */
@Slf4j
@RestController
@RequestMapping("category-condition")
public class CategoryConditionController {

    @Autowired
    ICategoryConditionService categoryConditionService;

    /***
     * @description 多条件查询分类筛选项列表
     * @param categoryConditionVO 分类筛选项VO对象
     * @return List<CategoryConditionVO>
     */
    @PostMapping("list")
    public ResponseResult<List<CategoryConditionVO>> categoryConditionList(@RequestBody CategoryConditionVO categoryConditionVO) {
        List<CategoryConditionVO> categoryConditionVOList = categoryConditionService.findList(categoryConditionVO);
        return ResponseResultBuild.successBuild(categoryConditionVOList);
    }

}
