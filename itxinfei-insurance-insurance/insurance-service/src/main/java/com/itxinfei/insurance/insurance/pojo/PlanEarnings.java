package com.itxinfei.insurance.insurance.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：方案给付
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_plan_earnings")
public class PlanEarnings extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public PlanEarnings(Long id,String dataState,Long palnId,String earningsType,Integer periods,String earningsJson){
        super(id, dataState);
        this.palnId=palnId;
        this.earningsType=earningsType;
        this.periods=periods;
        this.earningsJson=earningsJson;
    }

        private Long palnId;

        private String earningsType;

        private Integer periods;

        private String earningsJson;

}
