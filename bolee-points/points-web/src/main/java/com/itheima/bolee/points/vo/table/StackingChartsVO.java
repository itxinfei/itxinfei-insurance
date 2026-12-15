package com.itheima.bolee.points.vo.table;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * StackingChartsVO
 *
 * @author: wgl
 * @describe: StackingChartsVO对象--堆叠图VO类
 * @date: 2022/12/28 10:10
 */
@Data
@NoArgsConstructor
public class StackingChartsVO {

    @Builder
    public StackingChartsVO(List<String> label, List<StackingIndexVO> value){
        this.value=value;
        this.label=label;
    }

        private List<String> label;

        private List<StackingIndexVO> value;
}
