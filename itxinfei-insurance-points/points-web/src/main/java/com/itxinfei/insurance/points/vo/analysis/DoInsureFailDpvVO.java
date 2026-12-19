package com.itxinfei.insurance.points.vo.analysis;

import com.itxinfei.insurance.points.vo.table.LineChartsVO;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DnuVO
 * @describe: 30日|活跃用户数趋势
 * @date: 2022/12/28 10:10
 */
@Data
@NoArgsConstructor
public class DoInsureFailDpvVO {

    @Builder
    public DoInsureFailDpvVO(Long perNums, BigDecimal qoq, BigDecimal qoqLastWeek, Long total, BigDecimal average, LineChartsVO table) {
        this.perNums = perNums;
        this.qoq = qoq;
        this.qoqLastWeek = qoqLastWeek;
        this.total = total;
        this.average = average;
        this.table = table;
    }

        private Long perNums = 0L;

        private BigDecimal qoq = BigDecimal.ZERO;

        private BigDecimal qoqLastWeek = BigDecimal.ZERO;

        private Long total = 0L;

        private BigDecimal average = BigDecimal.ZERO;

        private LineChartsVO table;

}
