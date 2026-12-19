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
 * @Description：评估类目
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class HealthAssessmentVO extends BaseVO {

    @Builder
    public HealthAssessmentVO(Long id,String dataState,Long insuranceId,String assessmentKey,String assessmentKeyName,String assessmentVal,Integer sortNo,String remake){
        super(id, dataState);
        this.insuranceId=insuranceId;
        this.assessmentKey=assessmentKey;
        this.assessmentKeyName=assessmentKeyName;
        this.assessmentVal=assessmentVal;
        this.sortNo=sortNo;
        this.remake=remake;
    }

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long insuranceId;

        private String assessmentKey;

        private String assessmentKeyName;

        private String assessmentVal;

        private Integer sortNo;

        private String remake;

        private String[] checkedIds;
}
