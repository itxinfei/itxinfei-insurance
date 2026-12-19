package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：自选保险
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_self_selection")
public class SelfSelection extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public SelfSelection(Long id,String dataState,Long insuranceId,String relation,Integer sortNo){
        super(id, dataState);
        this.insuranceId=insuranceId;
        this.relation=relation;
        this.sortNo=sortNo;
    }

        private Long insuranceId;

        private String relation;

        private Integer sortNo;

}
