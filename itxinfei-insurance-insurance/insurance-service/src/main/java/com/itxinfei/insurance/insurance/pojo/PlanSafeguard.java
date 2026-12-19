package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：方案保障项
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_plan_safeguard")
public class PlanSafeguard extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public PlanSafeguard(Long id,String dataState,Long planId,String safeguardKey,String safeguardKeyName,String safeguardValue,String safeguardAsName,String safeguardType,String position,String remake,Integer sortNo){
        super(id, dataState);
        this.planId=planId;
        this.safeguardKey=safeguardKey;
        this.safeguardKeyName=safeguardKeyName;
        this.safeguardValue=safeguardValue;
        this.safeguardAsName=safeguardAsName;
        this.safeguardType=safeguardType;
        this.position=position;
        this.remake=remake;
        this.sortNo=sortNo;
    }

        private Long planId;

        private String safeguardKey;

        private String safeguardKeyName;

        private String safeguardValue;

        private String safeguardAsName;

        private String safeguardType;

        private String position;

        private String remake;

        private Integer sortNo;

}
