package com.itxinfei.insurance.insurance.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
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
public class SaleTopInsuranceVO extends BaseVO {

    @Builder
    public SaleTopInsuranceVO(Long id, String dataState, String checkRule, Long insuranceId, String insuranceName, String insuranceDetail, String comment, String remake, Long categoryNo, String companyNo) {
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

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long insuranceId;

        private String insuranceName;

        private String insuranceDetail;

        private String comment;

        private String remake;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long categoryNo;

        private String companyNo;

        private String[] checkedIds;
}
