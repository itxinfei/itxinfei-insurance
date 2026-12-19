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
import java.time.LocalDateTime;
import java.util.Date;
/**
 * @Description：给付计划订单
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class WarrantyEarningsOrderVO extends BaseVO {

    @Builder
    public WarrantyEarningsOrderVO(Long id,String dataState,String orderNo,BigDecimal premium,String warrantyNo,String currentPeriod,LocalDateTime scheduleTime,LocalDateTime actualTime,String orderState,String applicantName,String applicantIdentityCard,Integer sortNo){
        super(id, dataState);
        this.orderNo=orderNo;
        this.premium=premium;
        this.warrantyNo=warrantyNo;
        this.currentPeriod=currentPeriod;
        this.scheduleTime=scheduleTime;
        this.actualTime=actualTime;
        this.orderState=orderState;
        this.applicantName=applicantName;
        this.applicantIdentityCard=applicantIdentityCard;
        this.sortNo=sortNo;
    }

        private String orderNo;

        private BigDecimal premium;

        private String warrantyNo;

        private String currentPeriod;

        @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime scheduleTime;

        @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime actualTime;

        private String orderState;

        private String applicantName;

        private String applicantIdentityCard;

        private Integer sortNo;

        private String[] checkedIds;
}
