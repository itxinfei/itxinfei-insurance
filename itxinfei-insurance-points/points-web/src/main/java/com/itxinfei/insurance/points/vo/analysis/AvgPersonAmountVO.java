package com.itxinfei.insurance.points.vo.analysis;

import com.itxinfei.insurance.points.vo.table.LineChartsVO;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DnuVO
 * @describe: 累计保单客户数
 * @date: 2022/12/28 10:10
 */
@Data
@NoArgsConstructor
public class AvgPersonAmountVO {

    @Builder
    public AvgPersonAmountVO(BigDecimal personAmount, BigDecimal qoq, BigDecimal qoqLastWeek, BigDecimal total, BigDecimal average, LineChartsVO table) {
        this.personAmount = personAmount;
        this.qoq = qoq;
        this.qoqLastWeek = qoqLastWeek;
        this.total = total;
        this.average = average;
        this.table = table;
    }

        private BigDecimal personAmount = BigDecimal.ZERO;

        private BigDecimal qoq = BigDecimal.ZERO;

        private BigDecimal qoqLastWeek = BigDecimal.ZERO;

        private BigDecimal total = BigDecimal.ZERO;

        private BigDecimal average = BigDecimal.ZERO;

        private LineChartsVO table;

}
