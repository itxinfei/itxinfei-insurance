package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * @Description：客户关系表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_customer_relation")
public class CustomerRelation extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public CustomerRelation(Long id,String dataState,String relation,String name,String identityCard,String companyNo,Integer sortNo,String socialSecurity,String customerId){
        super(id, dataState);
        this.relation=relation;
        this.name=name;
        this.identityCard=identityCard;
        this.companyNo=companyNo;
        this.sortNo=sortNo;
        this.socialSecurity=socialSecurity;
        this.customerId = customerId;
    }

        private String relation;

        private String name;

        private String identityCard;

        private String cityNo;

        private BigDecimal income;

        private String companyNo;

        private Integer sortNo;

        private String socialSecurity;

        private String customerId;

}