package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：筛选项
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_condition")
public class Condition extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public Condition(Long id,String dataState,String conditionKey,String conditionKeyName,String conditionVal,Integer sortNo,String remake){
        super(id, dataState);
        this.conditionKey=conditionKey;
        this.conditionKeyName=conditionKeyName;
        this.conditionVal=conditionVal;
        this.sortNo=sortNo;
        this.remake=remake;
    }

        private String conditionKey;

        private String conditionKeyName;

        private String conditionVal;

        private Integer sortNo;

        private String remake;

}
