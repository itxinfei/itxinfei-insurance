package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：绑卡信息
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_customer_card")
public class CustomerCard extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public CustomerCard(Long id,String dataState,String customerId,String bankName,String bankAddress,String bankCardNo,String isDefault,String bankReservedPhoneNum){
        super(id, dataState);
        this.customerId=customerId;
        this.bankName=bankName;
        this.bankAddress=bankAddress;
        this.bankCardNo=bankCardNo;
        this.isDefault=isDefault;
        this.bankReservedPhoneNum = bankReservedPhoneNum;
    }

        private String customerId;

        private String bankName;

        private String bankAddress;

        private String bankCardNo;

        private String isDefault;

        private String bankReservedPhoneNum;

}
