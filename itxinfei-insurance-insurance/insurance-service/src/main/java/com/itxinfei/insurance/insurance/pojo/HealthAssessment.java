package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：评估类目
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_health_assessment")
public class HealthAssessment extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public HealthAssessment(Long id,String dataState,Long insuranceId,String assessmentKey,String assessmentKeyName,String assessmentVal,Integer sortNo,String remake){
        super(id, dataState);
        this.insuranceId=insuranceId;
        this.assessmentKey=assessmentKey;
        this.assessmentKeyName=assessmentKeyName;
        this.assessmentVal=assessmentVal;
        this.sortNo=sortNo;
        this.remake=remake;
    }

        private Long insuranceId;

        private String assessmentKey;

        private String assessmentKeyName;

        private String assessmentVal;

        private Integer sortNo;

        private String remake;

}
