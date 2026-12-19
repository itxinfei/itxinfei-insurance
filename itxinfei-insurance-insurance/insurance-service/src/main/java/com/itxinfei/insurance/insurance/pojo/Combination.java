package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：组合方案
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_combination")
public class Combination extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public Combination(Long id,String dataState,String combinationName,String riskAnalysis,String riskScenario){
        super(id, dataState);
        this.combinationName=combinationName;
        this.riskAnalysis=riskAnalysis;
        this.riskScenario=riskScenario;
    }

        private String combinationName;

        private String riskAnalysis;

        private String riskScenario;

}
