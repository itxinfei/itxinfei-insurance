package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：保险系数项
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_insurance_coefficent")
public class InsuranceCoefficent extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public InsuranceCoefficent(String isShow,String coefficentType, Long id, String dataState, Long insuranceId, String coefficentKey, String coefficentKeyName, String coefficentValue, BigDecimal score, String isDefault, Integer sortNo){
        super(id, dataState);
        this.insuranceId=insuranceId;
        this.coefficentKey=coefficentKey;
        this.coefficentKeyName=coefficentKeyName;
        this.coefficentValue=coefficentValue;
        this.coefficentType=coefficentType;
        this.score=score;
        this.isDefault=isDefault;
        this.isShow=isShow;
        this.sortNo=sortNo;
    }

        private Long insuranceId;

        private String coefficentKey;

        private String coefficentKeyName;

        private String coefficentValue;

        private String coefficentType;

        private String coefficentAsName;

        private BigDecimal score;

        private String isDefault;

        private String isShow;

        private Integer sortNo;

}
