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
import java.util.Date;
import java.util.List;

/**
 * @Description：保险方案
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class InsurancePlanVO extends BaseVO {

    @Builder
    public InsurancePlanVO(Long planNo,BigDecimal maxPriceYear,BigDecimal maxPriceMonth,BigDecimal maxPriceWeek,BigDecimal maxPriceAllIn,Long id,String dataState,Long insuranceId,String palnName,String palnRemake,BigDecimal price,String priceUnit,Integer sortNo,Long[] insuranceIds){
        super(id, dataState);
        this.insuranceId=insuranceId;
        this.palnName=palnName;
        this.palnRemake=palnRemake;
        this.price=price;
        this.priceUnit=priceUnit;
        this.sortNo=sortNo;
        this.maxPriceYear =maxPriceYear;
        this.maxPriceMonth =maxPriceMonth;
        this.maxPriceWeek =maxPriceWeek;
        this.maxPriceAllIn=maxPriceAllIn;
        this.insuranceIds = insuranceIds;
        this.planNo=planNo;
    }

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long insuranceId;

        private String palnName;

        private Long planNo;

        private String palnRemake;

        private BigDecimal price;

        private String priceUnit;

        private BigDecimal maxPriceYear;

        private BigDecimal maxPriceMonth;

        private BigDecimal maxPriceWeek;

        private BigDecimal maxPriceAllIn;

        private Integer sortNo;

        private String[] checkedIds;

        private List<PlanSafeguardVO> planSafeguardVOs;

        private PlanEarningsVO planEarningsVO;

        private Long[] insuranceIds;
}
