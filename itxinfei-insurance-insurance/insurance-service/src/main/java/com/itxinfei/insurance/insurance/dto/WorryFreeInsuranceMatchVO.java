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
/**
 * @Description：省心配保险推荐记录
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class WorryFreeInsuranceMatchVO extends BaseVO {

    @Builder
    public WorryFreeInsuranceMatchVO(Long id,String dataState,String type,String insuranceJson,String insurancePlan,Long amount,String solution,String planSuggest,Long customerId,Integer sortNo,String insuranceId,BigDecimal price){
        super(id, dataState);
        this.type=type;
        this.insuranceJson=insuranceJson;
        this.insurancePlan=insurancePlan;
        this.amount=amount;
        this.solution=solution;
        this.planSuggest=planSuggest;
        this.customerId=customerId;
        this.sortNo=sortNo;
        this.insuranceId = insuranceId;
        this.price = price;
    }

        private String type;

        private String insuranceJson;

        private String insuranceId;
        private String insurancePlan;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long amount;

        private String solution;

        private String planSuggest;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long customerId;

        private Integer sortNo;

        private String[] checkedIds;

        private BigDecimal price;
}
