package com.itxinfei.insurance.insurance.pojo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.itxinfei.insurance.framework.commons.utils.CustomerInfoUtil;
import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.insurance.insurance.dto.CustomerCardVO;
import com.itxinfei.insurance.insurance.dto.CustomerInfoVO;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * @Description：合同被保人
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_warranty_insured")
public class WarrantyInsured extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public WarrantyInsured(String companyNo,Long id,String dataState,String warrantyNo,String insuredName,String insuredIdentityCard){
        super(id, dataState);
        this.warrantyNo=warrantyNo;
        this.insuredName=insuredName;
        this.insuredIdentityCard=insuredIdentityCard;
        this.companyNo = companyNo;
    }

        private String warrantyNo;

        private String insuredName;

        private String insuredIdentityCard;

        private String companyNo;

        @TableField(exist = false)
    private Integer age;

        @TableField(exist = false)
    private String birthday;

        @TableField(exist = false)
    private String sex;

    public WarrantyInsured(String warrantyNo, String insuredName, String insuredIdentityCard, String companyNo) {
        this.warrantyNo = warrantyNo;
        this.insuredName = insuredName;
        this.insuredIdentityCard = insuredIdentityCard;
        this.companyNo = companyNo;
        this.sex = CustomerInfoUtil.setSexByIdCard(insuredIdentityCard);
        this.age = CustomerInfoUtil.getAgeByIdCard(insuredIdentityCard);
        this.birthday = CustomerInfoUtil.getBirthDateByIdCard(insuredIdentityCard);
    }

}
