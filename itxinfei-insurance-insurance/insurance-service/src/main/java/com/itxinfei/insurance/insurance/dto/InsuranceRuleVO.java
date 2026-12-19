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
 * @Description：保险规则
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class InsuranceRuleVO extends BaseVO {

    @Builder
    public InsuranceRuleVO(Long id,String dataState,String rulesId,String insuranceId,String rulesType){
        super(id, dataState);
        this.rulesId=rulesId;
        this.insuranceId=insuranceId;
        this.rulesType=rulesType;
    }

        private String rulesId;

        private String insuranceId;

        private String rulesType;

        private String[] checkedIds;
}
