package com.itxinfei.insurance.insurance.dto;

import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import com.itxinfei.insurance.framework.commons.dto.file.FileVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;
/**
 * @Description：绑卡信息
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CustomerCardVO extends BaseVO {

    @Builder
    public CustomerCardVO(Long id,String dataState,List<FileVO> fileVOs,String customerId,String bankName,String bankAddress,String bankCardNo,String isDefault){
        super(id, dataState);
        this.customerId=customerId;
        this.bankName=bankName;
        this.bankAddress=bankAddress;
        this.bankCardNo=bankCardNo;
        this.isDefault=isDefault;
        this.fileVOs=fileVOs;
    }

        private String customerId;

        private String bankName;

        private String bankAddress;

        private String bankCardNo;

        private String isDefault;

        private List<FileVO> fileVOs;

        private String[] checkedIds;

        private String bankReservedPhoneNum;
}
