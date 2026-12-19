package com.itxinfei.insurance.insurance.dto;

import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import org.springframework.format.annotation.DateTimeFormat;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import com.itxinfei.insurance.framework.commons.dto.file.FileVO;
/**
 * @Description：保险分类
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CategoryVO extends BaseVO {

    @Builder
    public CategoryVO(List<Long> nodeFloors,Long id,String dataState,String parentCategoryNo,String categoryNo,String categoryName,String icon,String leafNode,String showIndex,String categoryType,Integer sortNo,String remake,String checkRule){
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
        this.nodeFloors = nodeFloors;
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

        private String[] checkedIds;

        private List<CategoryConditionVO> categoryConditionVOs;

        private List<CategoryCoefficentVO> categoryCoefficentVOs;

        private List<CategorySafeguardVO> categorySafeguardVOs;

        private String[] checkedCategoryNos;

        private List<Long> nodeFloors;
}
