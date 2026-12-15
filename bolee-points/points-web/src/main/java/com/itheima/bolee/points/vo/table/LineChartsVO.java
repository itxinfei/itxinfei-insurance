package com.itheima.bolee.points.vo.table;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * LineGraphVO
 *
 * @author: wgl
 * @describe: 直线图,柱状图VO类
 * @date: 2022/12/28 10:10
 */
@Data
@NoArgsConstructor
public class LineChartsVO {

    @Builder
    public LineChartsVO(List label, List value){
        this.value=value;
        this.label=label;
    }
        private List label;

        private List value;
}
