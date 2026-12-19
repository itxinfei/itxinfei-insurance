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
 * @Description：合同核保
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class WarrantyVerifyVO extends BaseVO {

    @Builder
    public WarrantyVerifyVO(Long id,String dataState,String warrantyNo,String companyNo,Integer sortNo,String verifyCode,String verifyMsg){
        super(id, dataState);
        this.warrantyNo=warrantyNo;
        this.companyNo=companyNo;
        this.sortNo=sortNo;
        this.verifyCode=verifyCode;
        this.verifyMsg=verifyMsg;
    }

        private String warrantyNo;

        private String companyNo;

        private Integer sortNo;

        private String verifyCode;

        private String verifyMsg;

        private String[] checkedIds;
}
