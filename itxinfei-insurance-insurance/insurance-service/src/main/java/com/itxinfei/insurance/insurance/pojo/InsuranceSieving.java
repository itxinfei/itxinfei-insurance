package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：初筛结果
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_insurance_sieving")
public class InsuranceSieving extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public InsuranceSieving(Long id,String dataState,String name,String sicksName,String sicksKey,Boolean result,Integer sortNo){
        super(id, dataState);
        this.name=name;
        this.sicksName=sicksName;
        this.sicksKey=sicksKey;
        this.result=result;
        this.sortNo=sortNo;
    }

        private String name;

        private String sicksName;

        private String sicksKey;

        private Boolean result;

        private Integer sortNo;

}
