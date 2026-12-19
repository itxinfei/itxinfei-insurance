package com.itxinfei.insurance.insurance.feign;

import com.itxinfei.insurance.framework.commons.dto.report.CategoryReportVO;
import com.itxinfei.insurance.framework.commons.utils.BeanConv;
import com.itxinfei.insurance.insurance.dto.CategoryVO;
import com.itxinfei.insurance.insurance.service.ICategoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Description：保险分类响应接口
 */
@Slf4j
@RestController
@RequestMapping("category-feign")
public class CategoryFeignController {

    @Autowired
    ICategoryService categoryService;

    /***
     * @description 多条件查询保险分类列表
     * @param categoryReportVO 保险分类VO对象
     * @return List<CategoryVO>
     */
    @PostMapping("list")
            public List<CategoryReportVO> categoryList(@RequestBody CategoryReportVO categoryReportVO) {
        CategoryVO categoryVO = BeanConv.toBean(categoryReportVO, CategoryVO.class);
        return BeanConv.toBeanList(categoryService.findList(categoryVO),CategoryReportVO.class);
    }
}
