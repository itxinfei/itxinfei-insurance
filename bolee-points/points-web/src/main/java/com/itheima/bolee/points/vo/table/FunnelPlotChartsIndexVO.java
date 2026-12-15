package com.itheima.bolee.points.vo.table;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * FunnelPlotGraphIndexVO
 *
 * @author: wgl
 * @describe: 漏斗图每个元素VO类
 * @date: 2022/12/28 10:10
 */
@Data
@NoArgsConstructor
public class FunnelPlotChartsIndexVO {

    @Builder
    public FunnelPlotChartsIndexVO(String name, Long value) {
        this.name = name;
        this.value = value;
    }

        private String name;

        private Long value;
}
