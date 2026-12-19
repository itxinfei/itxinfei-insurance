package com.itxinfei.insurance.framework.commons.dto.report;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import com.itxinfei.insurance.framework.commons.dto.file.FileVO;
import com.itxinfei.insurance.framework.commons.dto.security.CompanyVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Description：保险产品
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class InsuranceReportVO extends BaseVO {

    @Builder
    public InsuranceReportVO(Long id, String dataState, String publishNumber, Long categoryNo,String categoryName, Long recommendCategoryNo, String insuranceName, String goldSelection, String carefree, String showIndex, String labelsJson, String remakeJson, Long timeStart, String timeStartUnit, Long timeEnd, String timeEndUnit, String relation, Integer sortNo, String multiple, Long continuousInsuranceAge, String checkRule, String companyNo, String insuranceState, Integer grace, String graceUnit, Integer revival, String revivalUnit, String comment, String remake, Integer hesitation, Integer waits, List<FileVO> fileVOs, String[] checkedIds, BigDecimal operatingRate, BigDecimal individualAgentRate, BigDecimal platformAgentRate, CompanyVO companyVO, List<String> conditionVals) {
        super(id, dataState);
        this.publishNumber = publishNumber;
        this.categoryNo = categoryNo;
        this.categoryName = categoryName;
        this.recommendCategoryNo = recommendCategoryNo;
        this.insuranceName = insuranceName;
        this.goldSelection = goldSelection;
        this.carefree = carefree;
        this.showIndex = showIndex;
        this.labelsJson = labelsJson;
        this.remakeJson = remakeJson;
        this.timeStart = timeStart;
        this.timeStartUnit = timeStartUnit;
        this.timeEnd = timeEnd;
        this.timeEndUnit = timeEndUnit;
        this.relation = relation;
        this.sortNo = sortNo;
        this.multiple = multiple;
        this.continuousInsuranceAge = continuousInsuranceAge;
        this.checkRule = checkRule;
        this.companyNo = companyNo;
        this.insuranceState = insuranceState;
        this.grace = grace;
        this.graceUnit = graceUnit;
        this.revival = revival;
        this.revivalUnit = revivalUnit;
        this.comment = comment;
        this.remake = remake;
        this.hesitation = hesitation;
        this.waits = waits;
        this.fileVOs = fileVOs;
        this.checkedIds = checkedIds;
        this.operatingRate = operatingRate;
        this.individualAgentRate = individualAgentRate;
        this.platformAgentRate = platformAgentRate;
        this.companyVO = companyVO;
        this.conditionVals = conditionVals;
    }

        private String publishNumber;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long categoryNo;

        private String categoryName;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long recommendCategoryNo;

        private String insuranceName;

        private String goldSelection;

        private String carefree;

        private String showIndex;

        private String labelsJson;

        private String remakeJson;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long timeStart;

        private String timeStartUnit;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long timeEnd;

        private String timeEndUnit;

        private String relation;

        private Integer sortNo;

        private String multiple;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long continuousInsuranceAge;

        private String checkRule;

        private String companyNo;

        private String insuranceState;

        private Integer grace;

        private String graceUnit;

        private Integer revival;

        private String revivalUnit;

        private String comment;

        private String remake;

        private Integer hesitation;

        private Integer waits;

        private List<FileVO> fileVOs;

        private String[] checkedIds;

        private BigDecimal operatingRate;

        private BigDecimal individualAgentRate;

        private BigDecimal platformAgentRate;

        private CompanyVO companyVO;

        private List<String> conditionVals;

}
