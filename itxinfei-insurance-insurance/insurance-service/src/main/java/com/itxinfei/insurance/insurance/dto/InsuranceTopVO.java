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
 * @Description：人气保险
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class InsuranceTopVO extends BaseVO {

    @Builder
    public InsuranceTopVO(Long id,String dataState,Long insuranceId,String insuranceName,String categoryNo,String categoryType,String categoryName,Long palnId,BigDecimal price,String priceUnit,Long salesVolume){
        super(id, dataState);
        this.insuranceId=insuranceId;
        this.insuranceName=insuranceName;
        this.categoryNo=categoryNo;
        this.categoryType=categoryType;
        this.categoryName=categoryName;
        this.palnId=palnId;
        this.price=price;
        this.priceUnit=priceUnit;
        this.salesVolume=salesVolume;
    }

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long insuranceId;

        private String insuranceName;

        private String categoryNo;

        private String categoryType;

        private String categoryName;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long palnId;

        private BigDecimal price;

        private String priceUnit;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long salesVolume;

        private String[] checkedIds;
}
