package com.itheima.bolee.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.bolee.framework.commons.basic.ResponseResult;
import com.itheima.bolee.framework.commons.utils.ResponseResultBuild;
import com.itheima.bolee.insurance.dto.CategorySafeguardVO;
import com.itheima.bolee.insurance.service.ICategorySafeguardService;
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
            @ApiOperationSupport(includeParameters = {"categorySafeguardVO.categoryNo","categorySafeguardVO.safeguardKey","categorySafeguardVO.sortNo","categorySafeguardVO.remake"})
    public ResponseResult<List<CategorySafeguardVO>> categorySafeguardList(@RequestBody CategorySafeguardVO categorySafeguardVO) {
        List<CategorySafeguardVO> categorySafeguardVOList = categorySafeguardService.findList(categorySafeguardVO);
        return ResponseResultBuild.successBuild(categorySafeguardVOList);
    }

}
