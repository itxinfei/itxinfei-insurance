package com.itxinfei.insurance.insurance.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @ClassName EarningVO.java
 * @Description TODO
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode
public class EarningVO implements Serializable {

        private BigDecimal premium;

        private BigDecimal premiums;

        private Integer periods;

        private String periodicUnit;

        private String periodic;

        @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")//set
    private LocalDateTime putInEndTime;

        @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")//set
    private LocalDateTime actualGetStartTime;

        private String actualGetPeriodicUnit;

        private List<PeriodicVo> periodicVos ;

        private BigDecimal receivedAmounts ;

        private BigDecimal accumulatedEarnings;

        private BigDecimal multiple;

    @Builder
    public EarningVO(LocalDateTime putInEndTime,BigDecimal multiple,BigDecimal accumulatedEarnings,BigDecimal premium, BigDecimal premiums, Integer periods, String periodicUnit, String periodic, LocalDateTime actualGetStartTime, String actualGetPeriodicUnit, List<PeriodicVo> periodicVos, BigDecimal receivedAmounts) {
        this.premium = premium;
        this.premiums = premiums;
        this.periods = periods;
        this.periodicUnit = periodicUnit;
        this.periodic = periodic;
        this.putInEndTime = putInEndTime;
        this.actualGetStartTime = actualGetStartTime;
        this.actualGetPeriodicUnit = actualGetPeriodicUnit;
        this.periodicVos = periodicVos;
        this.receivedAmounts = receivedAmounts;
        this.accumulatedEarnings=accumulatedEarnings;
        this.multiple = multiple;
    }
}
