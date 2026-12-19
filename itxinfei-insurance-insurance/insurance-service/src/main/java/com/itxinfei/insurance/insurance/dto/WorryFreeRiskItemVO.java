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
 * @Description：
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class WorryFreeRiskItemVO extends BaseVO {

    @Builder
    public WorryFreeRiskItemVO(Long id,String dataState,String type,String names,Long customerId,Integer sortNo){
        super(id, dataState);
        this.type=type;
        this.names=names;
        this.customerId=customerId;
        this.sortNo=sortNo;
    }

        private String type;

        private String names;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long customerId;

        private Integer sortNo;

        private String[] checkedIds;
}
