package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * @Description：保险产品
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_insurance")
public class Insurance extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public Insurance(BigDecimal operatingRate, BigDecimal individualAgentRate, BigDecimal platformAgentRate, String goldSelection, String carefree, Long id, String dataState, String publishNumber, Long categoryNo, Long recommendCategoryNo, String insuranceName, String insuranceLabel, String showIndex, String labelsJson, String remakeJson, Long timeStart, String timeStartUnit, Long timeEnd, String timeEndUnit, String relation, Integer sortNo, String multiple, Long continuousInsuranceAge, String checkRule, String companyNo, String insuranceState, Integer grace, String graceUnit, Integer revival, String revivalUnit, String comment, String remake, Integer hesitation, Integer waits){
        super(id, dataState);
        this.publishNumber=publishNumber;
        this.categoryNo=categoryNo;
        this.recommendCategoryNo=recommendCategoryNo;
        this.insuranceName=insuranceName;
        this.goldSelection=goldSelection;
        this.carefree=carefree;
        this.showIndex=showIndex;
        this.labelsJson=labelsJson;
        this.remakeJson=remakeJson;
        this.timeStart=timeStart;
        this.timeStartUnit=timeStartUnit;
        this.timeEnd=timeEnd;
        this.timeEndUnit=timeEndUnit;
        this.relation=relation;
        this.sortNo=sortNo;
        this.multiple=multiple;
        this.continuousInsuranceAge=continuousInsuranceAge;
        this.checkRule=checkRule;
        this.companyNo=companyNo;
        this.insuranceState=insuranceState;
        this.grace=grace;
        this.graceUnit=graceUnit;
        this.revival=revival;
        this.revivalUnit=revivalUnit;
        this.comment=comment;
        this.remake=remake;
        this.hesitation=hesitation;
        this.waits=waits;
        this.operatingRate = operatingRate;
        this.individualAgentRate = individualAgentRate;
        this.platformAgentRate = platformAgentRate;
    }

        private String publishNumber;

        private Long categoryNo;

        private Long recommendCategoryNo;

        private String insuranceName;

        private String goldSelection;

        private String carefree;

        private String showIndex;

        private String labelsJson;

        private String remakeJson;

        private Long timeStart;

        private String timeStartUnit;

        private Long timeEnd;

        private String timeEndUnit;

        private String relation;

        private Integer sortNo;

        private String multiple;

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

        private BigDecimal operatingRate;

        private BigDecimal individualAgentRate;

        private BigDecimal platformAgentRate;

}
