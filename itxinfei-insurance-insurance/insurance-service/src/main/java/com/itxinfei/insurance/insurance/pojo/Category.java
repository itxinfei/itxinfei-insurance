package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：保险分类
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_category")
public class Category extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public Category(Long id,String dataState,String parentCategoryNo,String categoryNo,String categoryName,String icon,String leafNode,String showIndex,String categoryType,Integer sortNo,String remake,String checkRule){
        super(id, dataState);
        this.parentCategoryNo=parentCategoryNo;
        this.categoryNo=categoryNo;
        this.categoryName=categoryName;
        this.icon=icon;
        this.leafNode=leafNode;
        this.showIndex=showIndex;
        this.categoryType=categoryType;
        this.sortNo=sortNo;
        this.remake=remake;
        this.checkRule=checkRule;
    }

        private String parentCategoryNo;

        private String categoryNo;

        private String categoryName;

        private String icon;

        private String leafNode;

        private String showIndex;

        private String categoryType;

        private Integer sortNo;

        private String remake;

        private String checkRule;

}
