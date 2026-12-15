package com.itheima.bolee.points.vo.table;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * FunnelPlotGraphVO
 *
 * @author: wgl
 * @describe: 漏斗图VO类
 * @date: 2022/12/28 10:10
 */
@Data
@NoArgsConstructor
public class FunnelPlotChartsVO {

    @Builder
    public FunnelPlotChartsVO(List<String> label, List<FunnelPlotChartsIndexVO> value){
        this.value=value;
        this.label=label;
    }

        private List<String> label;

        private List<FunnelPlotChartsIndexVO> value;

}