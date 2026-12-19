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
 * @Description：分类系数项
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CategoryCoefficentVO extends BaseVO {

    @Builder
    public CategoryCoefficentVO(String coefficentKeyNamem,Long id,String dataState,String categoryNo,String coefficentKey,Integer sortNo,String remake,String coefficentType){
        super(id, dataState);
        this.categoryNo=categoryNo;
        this.coefficentKey=coefficentKey;
        this.coefficentKeyName = coefficentKeyName;
        this.sortNo=sortNo;
        this.remake=remake;
        this.coefficentType = coefficentType;
    }

        private String categoryNo;

        private String coefficentKey;

        private Integer sortNo;

        private String remake;

        private String coefficentKeyName;

        private String[] checkedIds;

        private String coefficentType;
}
