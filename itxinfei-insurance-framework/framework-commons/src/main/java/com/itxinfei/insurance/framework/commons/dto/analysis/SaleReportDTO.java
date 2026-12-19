package com.itxinfei.insurance.framework.commons.dto.analysis;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

/**
 * @ClassName SaleReportDTO.java
 * @Description 销售报表DTO
 */
@Data
@NoArgsConstructor
public class SaleReportDTO implements Serializable {

    @Builder
    public SaleReportDTO(BigDecimal totalAmountDay, BigDecimal avgPieceAmountDay, Long persons,
                         BigDecimal avgPersonAmountDay, Long totalWarrantyDay, LocalDate reportTime) {
        this.totalAmountDay = totalAmountDay;
        this.avgPieceAmountDay = avgPieceAmountDay;
        this.avgPersonAmountDay = avgPersonAmountDay;
        this.totalWarrantyDay = totalWarrantyDay;
        this.persons = persons;
        this.reportTime = reportTime;
    }

        private BigDecimal totalAmountDay;

        private BigDecimal avgPieceAmountDay;

        private BigDecimal avgPersonAmountDay;

        private Long totalWarrantyDay;

        private Long persons;

        @JsonDeserialize(using = LocalDateDeserializer.class)
    @JsonSerialize(using = LocalDateSerializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate reportTime;

}
