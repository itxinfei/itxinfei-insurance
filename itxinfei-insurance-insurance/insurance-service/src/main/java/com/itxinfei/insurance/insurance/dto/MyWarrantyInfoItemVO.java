package com.itxinfei.insurance.insurance.dto;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @ClassName MyWarrantyInfoVO.java
 * @Description 我的保险信息VO
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode
public class MyWarrantyInfoItemVO implements Serializable {

        private String warrantyType;

        private Integer nums;

    @Builder
    public MyWarrantyInfoItemVO(String warrantyType, Integer nums) {
        this.warrantyType = warrantyType;
        this.nums = nums;
    }
}
