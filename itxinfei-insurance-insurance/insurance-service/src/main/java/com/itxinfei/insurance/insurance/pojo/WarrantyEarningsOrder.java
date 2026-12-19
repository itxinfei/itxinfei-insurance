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
 * @Description：给付计划订单
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_warranty_earnings_order")
public class WarrantyEarningsOrder extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public WarrantyEarningsOrder(Long id,String dataState,String orderNo,BigDecimal premium,String warrantyNo,String currentPeriod,LocalDateTime scheduleTime,LocalDateTime actualTime,String orderState,String applicantName,String applicantIdentityCard,Integer sortNo){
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
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")//set
    private LocalDateTime scheduleTime;

        @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")//set
    private LocalDateTime actualTime;

        private String orderState;

        private String applicantName;

        private String applicantIdentityCard;

        private Integer sortNo;

}
