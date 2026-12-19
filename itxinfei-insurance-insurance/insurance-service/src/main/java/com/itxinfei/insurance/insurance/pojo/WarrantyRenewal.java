package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;
import java.util.Date;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：合同续期
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_warranty_renewal")
public class WarrantyRenewal extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public WarrantyRenewal(Long id,String dataState,String warrantyNo,Integer sortNo,LocalDateTime safeguardStartTime,LocalDateTime safeguardEndTime,String companyNo){
        super(id, dataState);
        this.warrantyNo=warrantyNo;
        this.sortNo=sortNo;
        this.safeguardStartTime=safeguardStartTime;
        this.safeguardEndTime=safeguardEndTime;
        this.companyNo=companyNo;
    }

        private String warrantyNo;

        private Integer sortNo;

        private LocalDateTime safeguardStartTime;

        private LocalDateTime safeguardEndTime;

        private String companyNo;

}
