package com.itheima.bolee.insurance.dto;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * SelfWarrantyVO
 *
 * @author: wgl
 * @describe: 个人保险数据对象
 * @date: 2022/12/28 10:10
 */
@Data
@NoArgsConstructor
public class SelfWarrantyVO{

    @Builder
    public SelfWarrantyVO(Integer insureNums, Integer insureIngNums,Integer notRenewalNums) {
        this.insureNums = insureNums;
        this.insureIngNums = insureIngNums;
        this.notRenewalNums = notRenewalNums;
    }

        private Integer insureNums;

        private Integer insureIngNums;

        private Integer notRenewalNums;

}
