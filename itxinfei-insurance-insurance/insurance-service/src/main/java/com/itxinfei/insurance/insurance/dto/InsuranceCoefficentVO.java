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
 * @Description：保险系数项
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class InsuranceCoefficentVO extends BaseVO {

    @Builder
    public InsuranceCoefficentVO(String isShow,String coefficentAsName,String coefficentType,Long id,String dataState,Long insuranceId,String coefficentKey,String coefficentKeyName,String coefficentValue,BigDecimal score,String isDefault,Integer sortNo,String[] checkedIds,Long[] instanceIds){
        super(id, dataState);
        this.insuranceId=insuranceId;
        this.coefficentKey=coefficentKey;
        this.coefficentKeyName=coefficentKeyName;
        this.coefficentValue=coefficentValue;
        this.coefficentType=coefficentType;
        this.coefficentAsName=coefficentAsName;
        this.score=score;
        this.isShow=isShow;
        this.isDefault=isDefault;
        this.sortNo=sortNo;
        this.checkedIds = checkedIds;
        this.instanceIds = instanceIds;
    }

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long insuranceId;

        private String coefficentKey;

        private String coefficentKeyName;

        private String coefficentType;

        private String coefficentAsName;

        private String coefficentValue;

        private BigDecimal score;

        private String isDefault;

        private String isShow;

        private Integer sortNo;

        private String[] checkedIds;

        private Long[] instanceIds;
}
