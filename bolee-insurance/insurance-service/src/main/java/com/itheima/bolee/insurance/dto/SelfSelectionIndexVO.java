package com.itheima.bolee.insurance.dto;

import com.itheima.bolee.framework.commons.dto.basic.BaseVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * SelfSelectionIndexVO
 *
 * @author: wgl
 * @describe: 自选保险首页列表
 * @date: 2022/12/28 10:10
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class SelfSelectionIndexVO extends BaseVO {

    @Builder
    public SelfSelectionIndexVO(Long id, String dataState, SelfSelectionVO selections, InsurancePlanVO insurancePlanVO) {
        super(id, dataState);
        this.selections = selections;
        this.insurancePlanVO = insurancePlanVO;
    }

        private SelfSelectionVO selections;

        private InsurancePlanVO insurancePlanVO;
}
