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
 * @Description：保障项
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class SafeguardVO extends BaseVO {

    @Builder
    public SafeguardVO(Long id,String dataState,String safeguardKey,String safeguardKeyName,String safeguardVal,String safeguardType,Integer sortNo,String remake,String[] checkedIds){
        super(id, dataState);
        this.safeguardKey=safeguardKey;
        this.safeguardKeyName=safeguardKeyName;
        this.safeguardVal=safeguardVal;
        this.safeguardType=safeguardType;
        this.sortNo=sortNo;
        this.remake=remake;
        this.checkedIds = checkedIds;

    }

        private String safeguardKey;

        private String safeguardKeyName;

        private String safeguardVal;

        private String safeguardType;

        private Integer sortNo;

        private String remake;

        private String[] checkedIds;
}
