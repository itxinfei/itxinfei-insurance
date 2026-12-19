package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：疾病表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_sick")
public class Sick extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public Sick(Long id,String dataState,String sickKey,String sickKeyName,String sickVal,String remake,String sickType){
        super(id, dataState);
        this.sickKey=sickKey;
        this.sickKeyName=sickKeyName;
        this.sickVal=sickVal;
        this.remake=remake;
        this.sickType=sickType;
    }

        private String sickKey;

        private String sickType;

        private String question;

        private String sickKeyName;

        private String sickVal;

        private String remake;

}
