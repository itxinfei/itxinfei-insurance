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
 * @Description：系数项
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CoefficentVO extends BaseVO {

    @Builder
    public CoefficentVO(String coefficentType,Long id,String dataState,String coefficentKey,String coefficentKeyName,String coefficentVal,Integer sortNo,String remake){
        super(id, dataState);
        this.coefficentKey=coefficentKey;
        this.coefficentKeyName=coefficentKeyName;
        this.coefficentVal=coefficentVal;
        this.sortNo=sortNo;
        this.remake=remake;
        this.coefficentType=coefficentType;
    }

        private String coefficentKey;

        private String coefficentKeyName;

        private String coefficentVal;

        private Integer sortNo;

        private String remake;

        private String coefficentType;

        private String[] checkedIds;
}
