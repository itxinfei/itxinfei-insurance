package com.itxinfei.insurance.insurance.dto;

import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import com.itxinfei.insurance.insurance.pojo.Insurance;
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
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

/**
 * @Description：保险合同
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class WarrantyVO extends BaseVO {

    @Builder
    public WarrantyVO(Long categoryNo,Long id, String dataState, Long insuranceId, String insuranceName, String insuranceJson, String warrantyNo, String applicantName, String applicantIdentityCard, String companyNo, String companyName, LocalDateTime safeguardStartTime, LocalDateTime safeguardEndTime, BigDecimal premium, BigDecimal premiums, String autoWarrantyExtension, String warrantyState, String underwritingState, Integer periods, String periodicUnit, Integer dutyPeriod, Integer sortNo, LocalDateTime hesitationTime, LocalDateTime waitTime, Integer grace, String graceUnit, Integer revival, String revivalUnit, String[] checkedIds, List<CustomerRelationVO> customerRelationVOs, String agentId, String agentName,String[] warrantyStates,List<WarrantyInsuredVO> insuredVOS) {
        super(id, dataState);
        this.insuranceId = insuranceId;
        this.insuranceName = insuranceName;
        this.insuranceJson = insuranceJson;
        this.warrantyNo = warrantyNo;
        this.applicantName = applicantName;
        this.applicantIdentityCard = applicantIdentityCard;
        this.companyNo = companyNo;
        this.companyName = companyName;
        this.safeguardStartTime = safeguardStartTime;
        this.safeguardEndTime = safeguardEndTime;
        this.premium = premium;
        this.premiums = premiums;
        this.autoWarrantyExtension = autoWarrantyExtension;
        this.warrantyState = warrantyState;
        this.underwritingState = underwritingState;
        this.periods = periods;
        this.periodicUnit = periodicUnit;
        this.dutyPeriod = dutyPeriod;
        this.sortNo = sortNo;
        this.hesitationTime = hesitationTime;
        this.waitTime = waitTime;
        this.grace = grace;
        this.graceUnit = graceUnit;
        this.revival = revival;
        this.revivalUnit = revivalUnit;
        this.checkedIds = checkedIds;
        this.customerRelationVOs = customerRelationVOs;
        this.agentId = agentId;
        this.agentName = agentName;
        this.warrantyStates = warrantyStates;
        this.insuredVOS = insuredVOS;
        this.categoryNo = categoryNo;
    }

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long insuranceId;

        private String insuranceName;

        private String insuranceJson;

        private Long categoryNo;

        private String warrantyNo;

        private String applicantName;

        private String applicantIdentityCard;

        private String companyNo;

        private String companyName;

        @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime safeguardStartTime;

        @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime safeguardEndTime;

        private BigDecimal premium;

        private BigDecimal premiums;

        private String autoWarrantyExtension;

        private String warrantyState;

        private String underwritingState;

        private String approveState;

        private Integer periods;

        private String periodicUnit;

        private Integer dutyPeriod;

        private Integer sortNo;

        @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime hesitationTime;

        @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime waitTime;

        private Integer grace;

        private String graceUnit;

        private Integer revival;

        private String revivalUnit;

        private String[] checkedIds;

        private List<CustomerRelationVO> customerRelationVOs;

        private String agentId;

        private String agentName;

        private String[] warrantyStates;

        private List<WarrantyOrderVO> warrantyOrderVOList;

        private List<WarrantyInsuredVO> insuredVOS;

        private List<String> warrantyNos;
}
