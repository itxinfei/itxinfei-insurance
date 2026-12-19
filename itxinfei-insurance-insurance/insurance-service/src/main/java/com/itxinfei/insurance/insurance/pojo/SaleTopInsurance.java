package com.itxinfei.insurance.insurance.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @Description：
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_sale_top_insurance")
public class SaleTopInsurance extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public SaleTopInsurance(Long id, String dataState, String checkRule, Long insuranceId, String insuranceName, String insuranceDetail, String comment, String remake, Long categoryNo, String companyNo) {
        super(id, dataState);
        this.checkRule = checkRule;
        this.insuranceId = insuranceId;
        this.insuranceName = insuranceName;
        this.insuranceDetail = insuranceDetail;
        this.comment = comment;
        this.remake = remake;
        this.categoryNo = categoryNo;
        this.companyNo = companyNo;
    }

        private String checkRule;

        private Long insuranceId;

        private String insuranceName;

        private String insuranceDetail;

        private String comment;

        private String remake;

        private Long categoryNo;

        private String companyNo;

}
