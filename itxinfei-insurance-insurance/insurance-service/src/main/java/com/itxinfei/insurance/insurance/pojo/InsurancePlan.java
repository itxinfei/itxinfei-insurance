package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：保险方案
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_insurance_plan")
public class InsurancePlan extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public InsurancePlan(Long planNo,BigDecimal maxPriceYear,BigDecimal maxPriceMonth,BigDecimal maxPriceWeek,BigDecimal maxPriceAllIn,Long id,String dataState,Long insuranceId,String palnName,String palnRemake,BigDecimal price,String priceUnit,Integer sortNo){
        super(id, dataState);
        this.insuranceId=insuranceId;
        this.palnName=palnName;
        this.palnRemake=palnRemake;
        this.price=price;
        this.priceUnit=priceUnit;
        this.sortNo=sortNo;
        this.maxPriceYear =maxPriceYear;
        this.maxPriceMonth =maxPriceMonth;
        this.maxPriceWeek =maxPriceWeek;
        this.maxPriceAllIn=maxPriceAllIn;
        this.planNo=planNo;
    }

        private Long insuranceId;

        private String palnName;

        private Long planNo;

        private String palnRemake;

        private BigDecimal price;

        private String priceUnit;

        private BigDecimal maxPriceYear;

        private BigDecimal maxPriceMonth;

        private BigDecimal maxPriceWeek;

        private BigDecimal maxPriceAllIn;

        private Integer sortNo;

}
