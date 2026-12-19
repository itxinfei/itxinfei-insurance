package com.itxinfei.insurance.insurance.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @Description：客户信息表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_customer_info")
public class CustomerInfo extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public CustomerInfo(String identityCard,Long id,String dataState,String customerId,String remark,String cityName,BigDecimal income,BigDecimal liabilities,String realNameAuthentication,String bindingCard){
        super(id, dataState);
        this.customerId=customerId;
        this.remark=remark;
        this.cityName=cityName;
        this.income=income;
        this.liabilities=liabilities;
        this.realNameAuthentication=realNameAuthentication;
        this.bindingCard=bindingCard;
        this.identityCard = identityCard;
    }

        private String customerId;

        private String remark;

        private String cityName;

        private BigDecimal income;

        private BigDecimal liabilities;

        private String realNameAuthentication;

        private String bindingCard;

        private String identityCard;
}
