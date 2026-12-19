package com.itxinfei.insurance.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.dto.basic.TreeVO;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.insurance.dto.CategoryVO;
import com.itxinfei.insurance.insurance.service.ICategoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：保险分类响应接口
 */
@Slf4j
@RestController
@RequestMapping("category")
public class CategoryController {

    @Autowired
    ICategoryService categoryService;

    /***
     * @description 多条件查询保险分类分页
     * @param categoryVO 保险分类VO查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<CategoryVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
    public ResponseResult<Page<CategoryVO>> findCategoryVOPage(
                                    @RequestBody CategoryVO categoryVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<CategoryVO> categoryVOPage = categoryService.findPage(categoryVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(categoryVOPage);
    }

    /**
     * @Description 保存保险分类
     * @param categoryVO 保险分类VO对象
     * @return CategoryVO
     */
    @PutMapping
    public ResponseResult<CategoryVO> createCategory(@RequestBody CategoryVO categoryVO) {
        CategoryVO categoryVOResult = categoryService.save(categoryVO);
        return ResponseResultBuild.successBuild(categoryVOResult);
    }

    /**
     * @Description 修改保险分类
     * @param categoryVO 保险分类VO对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
    public ResponseResult<Boolean> updateCategory(@RequestBody CategoryVO categoryVO) {
        Boolean flag = categoryService.update(categoryVO);
        return ResponseResultBuild.successBuild(flag);
    }

    /**
     * @Description 删除保险分类
     * @param categoryVO 刪除条件：checkedIds 不可为空
     * @return
     */
    @DeleteMapping
    public ResponseResult<Boolean> deleteCategory(@RequestBody CategoryVO categoryVO) {
        Boolean flag = categoryService.delete(categoryVO.getCheckedIds());
        return ResponseResultBuild.successBuild(flag);
    }

    /***
     * @description 多条件查询保险分类列表
     * @param categoryVO 保险分类VO对象
     * @return List<CategoryVO>
     */
    @PostMapping("list")
    public ResponseResult<List<CategoryVO>> categoryList(@RequestBody CategoryVO categoryVO) {
        List<CategoryVO> categoryVOList = categoryService.findList(categoryVO);
        return ResponseResultBuild.successBuild(categoryVOList);
    }

    /**
     * @Description 分类树形
     * @param categoryVO 分类对象
     * @return
     */
    @PostMapping("tree")
    public ResponseResult<TreeVO> categoryTreeVO(@RequestBody CategoryVO categoryVO) {
        TreeVO treeVO = categoryService.categoryTreeVO(categoryVO.getParentCategoryNo(), categoryVO.getCategoryType(),categoryVO.getCheckedCategoryNos());
        return ResponseResultBuild.successBuild(treeVO);
    }

}
