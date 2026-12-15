package com.itheima.bolee.points.vo.table;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * PiGraphVO
 *
 * @author: wgl
 * @describe: PiGraphVO对象--饼图VO类
 * @date: 2022/12/28 10:10
 */
@Data
@NoArgsConstructor
public class PiChartsVO {

    @Builder
    public PiChartsVO(BigDecimal value, String name){
        this.value=value;
        this.name=name;
    }

        private BigDecimal value;

        private String name;
}
