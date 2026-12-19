package com.itxinfei.insurance.insurance.dto;

import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import com.itxinfei.insurance.framework.commons.dto.file.FileVO;
import com.itxinfei.insurance.insurance.validator.anno.IdentityCard;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
/**
 * @Description：客户信息表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CustomerInfoVO extends BaseVO {

    @Builder
    public CustomerInfoVO(String identityCard,Long id,String dataState,List<FileVO> fileVOs,String customerId,String remark,String cityName,BigDecimal income,BigDecimal liabilities,String realNameAuthentication,String bindingCard,String name){
        super(id, dataState);
        this.customerId=customerId;
        this.remark=remark;
        this.cityName=cityName;
        this.income=income;
        this.liabilities=liabilities;
        this.realNameAuthentication=realNameAuthentication;
        this.bindingCard=bindingCard;
        this.fileVOs=fileVOs;
        this.identityCard = identityCard;
        this.name = name;
    }

        private String customerId;

        private String remark;

        private String cityName;

        private BigDecimal income;

        private BigDecimal liabilities;

        private String realNameAuthentication;

        private String bindingCard;

        private List<FileVO> fileVOs;

        private String[] checkedIds;

        private String name;

        @IdentityCard(message = "身份证号格式错误")
    private String identityCard;

}
