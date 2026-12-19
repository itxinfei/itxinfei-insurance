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
 * @Description：风险表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class RiskVO extends BaseVO {

    @Builder
    public RiskVO(Long id,String dataState,String riskTypeKey,String riskTypeName,String riskKey,String riskName,Integer sortNo){
        super(id, dataState);
        this.riskTypeKey=riskTypeKey;
        this.riskTypeName=riskTypeName;
        this.riskKey=riskKey;
        this.riskName=riskName;
        this.sortNo=sortNo;
    }

        private String riskTypeKey;

        private String riskTypeName;

        private String riskKey;

        private String riskName;

        private Integer sortNo;

        private String[] checkedIds;
}
