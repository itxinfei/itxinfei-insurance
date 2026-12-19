package com.itxinfei.insurance.points.vo.analysis;

import com.itxinfei.insurance.points.vo.table.LineChartsVO;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DnuVO
 * @describe: 7日|活跃时段分布
 * @date: 2022/12/28 10:10
 */
@Data
@NoArgsConstructor
public class DauTimeVO {

    @Builder
    public DauTimeVO(Long perNums, BigDecimal qoq, BigDecimal qoqLastWeek, Long total, BigDecimal average, LineChartsVO table) {
        this.perNums = perNums;
        this.qoq = qoq;
        this.qoqLastWeek = qoqLastWeek;
        this.total = total;
        this.average = average;
        this.table = table;
    }

        private Long perNums = 0L;

        private BigDecimal qoq = new BigDecimal(100);

        private BigDecimal qoqLastWeek = new BigDecimal(100);

        private Long total = 0L;

        private BigDecimal average = BigDecimal.ZERO;

        private LineChartsVO table;

}
