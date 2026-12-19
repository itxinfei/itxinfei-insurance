package com.itxinfei.insurance.insurance.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.itxinfei.insurance.insurance.rule.advice.AdviceHealthDTO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @ClassName DoInsureVo.java
 * @Description 投保请求Vo
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode
public class DoInsureVo implements Serializable {

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long insuranceId;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long insurancePlanId;

        private String companyNo;

        private List<String> customerRelationIds;

        @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime safeguardStartTime;

        private List<Long> insuranceCoefficentIds;

        private BigDecimal price;

        private String checkRule;

        private String agentId;

        private String agentName;

        private String isProblem;

        private AdviceHealthDTO adviceHealthDTO;

    @Builder
    public DoInsureVo(String isProblem,Long insuranceId, Long insurancePlanId, String companyNo, List<String> customerRelationIds, LocalDateTime safeguardStartTime, List<Long> insuranceCoefficentIds, BigDecimal price,String checkRule) {
        this.insuranceId = insuranceId;
        this.insurancePlanId = insurancePlanId;
        this.companyNo = companyNo;
        this.customerRelationIds = customerRelationIds;
        this.safeguardStartTime = safeguardStartTime;
        this.insuranceCoefficentIds = insuranceCoefficentIds;
        this.price = price;
        this.checkRule = checkRule;
        this.isProblem = isProblem;
    }
}
