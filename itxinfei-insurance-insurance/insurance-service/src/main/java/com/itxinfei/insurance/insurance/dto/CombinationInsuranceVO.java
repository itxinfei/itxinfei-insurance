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
 * @Description：组合保险
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CombinationInsuranceVO extends BaseVO {

    @Builder
    public CombinationInsuranceVO(Long id,String dataState,Long combinationId,Long insuranceId,String suggest,String thinking,String priority){
        super(id, dataState);
        this.combinationId=combinationId;
        this.insuranceId=insuranceId;
        this.suggest=suggest;
        this.thinking=thinking;
        this.priority=priority;
    }

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long combinationId;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long insuranceId;

        private String suggest;

        private String thinking;

        private String priority;

        private List<InsuranceVO> insurances;

        private String[] checkedIds;
}
