package com.itxinfei.insurance.framework.commons.dto.report;

import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @Description：保险分类
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CategoryReportVO extends BaseVO {

    @Builder
    public CategoryReportVO(Long id, String dataState, String parentCategoryNo, String categoryNo, String categoryName, String icon, String leafNode, String showIndex, String categoryType, Integer sortNo, String remake, String checkRule, String[] checkedIds, String[] checkedCategoryNos, List<Long> nodeFloors) {
        super(id, dataState);
        this.parentCategoryNo = parentCategoryNo;
        this.categoryNo = categoryNo;
        this.categoryName = categoryName;
        this.icon = icon;
        this.leafNode = leafNode;
        this.showIndex = showIndex;
        this.categoryType = categoryType;
        this.sortNo = sortNo;
        this.remake = remake;
        this.checkRule = checkRule;
        this.checkedIds = checkedIds;
        this.checkedCategoryNos = checkedCategoryNos;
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

        private String[] checkedCategoryNos;

        private List<Long> nodeFloors;
}
