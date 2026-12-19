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
public class WarrantyNumVO {

    @Builder
    public WarrantyNumVO(Long warrantyNums, BigDecimal qoq, BigDecimal qoqLastWeek, Long total, BigDecimal average, LineChartsVO table) {
        this.warrantyNums = warrantyNums;
        this.qoq = qoq;
        this.qoqLastWeek = qoqLastWeek;
        this.total = total;
        this.average = average;
        this.table = table;
    }

        private Long warrantyNums = 0L;

        private BigDecimal qoq = BigDecimal.ZERO;

        private BigDecimal qoqLastWeek = BigDecimal.ZERO;

        private Long total = 0L;

        private BigDecimal average = BigDecimal.ZERO;

        private LineChartsVO table;

}
