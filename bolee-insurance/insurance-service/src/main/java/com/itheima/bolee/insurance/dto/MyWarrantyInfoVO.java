package com.itheima.bolee.insurance.dto;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * MyWarrantyInfoVO
 *
 * @author: wgl
 * @describe: 总的我的保单信息对象
 * @date: 2022/12/28 10:10
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode
public class MyWarrantyInfoVO implements Serializable {

        private List<MyWarrantyInfoItemVO> data;

        private Integer nums;

    @Builder
    public MyWarrantyInfoVO(List<MyWarrantyInfoItemVO> data, Integer nums) {
        this.data = data;
        this.nums = nums;
    }
}
