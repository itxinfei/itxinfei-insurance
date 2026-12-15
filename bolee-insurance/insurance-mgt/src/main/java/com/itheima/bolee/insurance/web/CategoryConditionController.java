package com.itheima.bolee.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.bolee.framework.commons.basic.ResponseResult;
import com.itheima.bolee.framework.commons.utils.ResponseResultBuild;
import com.itheima.bolee.insurance.dto.CategoryConditionVO;
import com.itheima.bolee.insurance.service.ICategoryConditionService;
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
            @ApiOperationSupport(includeParameters = {"categoryConditionVO.categoryNo","categoryConditionVO.conditionKey","categoryConditionVO.sortNo","categoryConditionVO.remake"})
    public ResponseResult<List<CategoryConditionVO>> categoryConditionList(@RequestBody CategoryConditionVO categoryConditionVO) {
        List<CategoryConditionVO> categoryConditionVOList = categoryConditionService.findList(categoryConditionVO);
        return ResponseResultBuild.successBuild(categoryConditionVOList);
    }

}
