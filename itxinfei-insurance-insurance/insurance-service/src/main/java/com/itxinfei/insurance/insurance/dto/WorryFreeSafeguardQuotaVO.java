package com.itxinfei.insurance.insurance.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @Description：省心配流程保障配额记录
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class WorryFreeSafeguardQuotaVO extends BaseVO {

    @Builder
    public WorryFreeSafeguardQuotaVO(Long id, String dataState, String safeguards, Long medicalAmount, Long accidentAmount, Long dieAmount, Long seriousAmount, Long customerId, Integer sortNo) {
        super(id, dataState);
        this.safeguards = safeguards;
        this.medicalAmount = medicalAmount;
        this.accidentAmount = accidentAmount;
        this.dieAmount = dieAmount;
        this.seriousAmount = seriousAmount;
        this.customerId = customerId;
        this.sortNo = sortNo;
    }

        private String safeguards;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long medicalAmount;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long accidentAmount;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long dieAmount;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long seriousAmount;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long customerId;

        private Integer sortNo;

        private String[] checkedIds;
}
