package com.itxinfei.insurance.points.vo.table;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * StackingIndexVO
 *
 * @describe: 堆叠元素VO类
 * @date: 2022/12/28 10:10
 */
@Data
@NoArgsConstructor
public class StackingIndexVO {

    @Builder
    public StackingIndexVO(List<Long> data, String name){
        this.data=data;
        this.name=name;
    }

        private String name;

        private List<Long> data;
}
