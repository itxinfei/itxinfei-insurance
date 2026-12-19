package com.itxinfei.insurance.insurance.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;
import java.util.Date;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * @Description：保险合同
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_warranty")
public class Warranty extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public Warranty(Long id, String dataState, Long insuranceId, String insuranceName, String insuranceJson, String warrantyNo, String applicantName, String applicantIdentityCard, String companyNo, String companyName, LocalDateTime safeguardStartTime, LocalDateTime safeguardEndTime, BigDecimal premium, BigDecimal premiums, String autoWarrantyExtension, String warrantyState, String underwritingState, Integer periods, Integer dutyPeriod, Integer sortNo, LocalDateTime hesitationTime, LocalDateTime waitTime, Integer grace, String graceUnit, Integer revival, String revivalUnit, String periodicUnit, String agentId, String agentName) {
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
        this.dutyPeriod = dutyPeriod;
        this.sortNo = sortNo;
        this.hesitationTime = hesitationTime;
        this.waitTime = waitTime;
        this.grace = grace;
        this.graceUnit = graceUnit;
        this.revival = revival;
        this.revivalUnit = revivalUnit;
        this.periodicUnit = periodicUnit;
        this.agentId = agentId;
        this.agentName = agentName;
    }

        private Long insuranceId;

        private String insuranceName;

        private String insuranceJson;

        private String warrantyNo;

        private String applicantName;

        private String applicantIdentityCard;

        private String companyNo;

        private String companyName;

        @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")//set
    private LocalDateTime safeguardStartTime;

        @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")//set
    private LocalDateTime safeguardEndTime;

        private BigDecimal premium;

        private BigDecimal premiums;

        private String autoWarrantyExtension;

        private String warrantyState;

        private String underwritingState;

        private String approveState;

        private Integer periods;

        private Integer dutyPeriod;

        private Integer sortNo;

        @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")//set
    private LocalDateTime hesitationTime;

        @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")//set
    private LocalDateTime waitTime;

        private Integer grace;

        private String graceUnit;

        private Integer revival;

        private String revivalUnit;

        private String periodicUnit;

        private String agentId;

        private String agentName;
}
