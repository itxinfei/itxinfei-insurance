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
 * @Description：方案给付
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class PlanEarningsVO extends BaseVO {

    @Builder
    public PlanEarningsVO(Long id,String dataState,Long palnId,String earningsType,Integer periods,String earningsJson){
        super(id, dataState);
        this.palnId=palnId;
        this.earningsType=earningsType;
        this.periods=periods;
        this.earningsJson=earningsJson;
    }

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long palnId;

        private String earningsType;

        private Integer periods;

        private String earningsJson;

        private String[] checkedIds;
}
