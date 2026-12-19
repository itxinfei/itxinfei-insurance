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
 * @Description：保险筛选项
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class InsuranceConditionVO extends BaseVO {

    @Builder
    public InsuranceConditionVO(Long id, String dataState, String insuranceId, String conditionKey, String conditionKeyName, String conditionVal, Integer sortNo, String remake, String[] checkedIds,Long[] insuranceIds){
        super(id, dataState);
        this.insuranceId=insuranceId;
        this.conditionKey=conditionKey;
        this.conditionKeyName=conditionKeyName;
        this.conditionVal=conditionVal;
        this.sortNo=sortNo;
        this.remake=remake;
        this.checkedIds = checkedIds;
        this.insuranceIds= insuranceIds;
    }

        private String insuranceId;

        private String conditionKey;

        private String conditionKeyName;

        private String conditionVal;

        private Integer sortNo;

        private String remake;

        private String[] checkedIds;

        private Long[] insuranceIds;
}
