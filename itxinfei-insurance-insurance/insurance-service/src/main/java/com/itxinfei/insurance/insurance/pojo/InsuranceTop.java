package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：人气保险
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_insurance_top")
public class InsuranceTop extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public InsuranceTop(Long id,String dataState,Long insuranceId,String insuranceName,String categoryNo,String categoryType,String categoryName,Long palnId,BigDecimal price,String priceUnit,Long salesVolume){
        super(id, dataState);
        this.insuranceId=insuranceId;
        this.insuranceName=insuranceName;
        this.categoryNo=categoryNo;
        this.categoryType=categoryType;
        this.categoryName=categoryName;
        this.palnId=palnId;
        this.price=price;
        this.priceUnit=priceUnit;
        this.salesVolume=salesVolume;
    }

        private Long insuranceId;

        private String insuranceName;

        private String categoryNo;

        private String categoryType;

        private String categoryName;

        private Long palnId;

        private BigDecimal price;

        private String priceUnit;

        private Long salesVolume;

}
