package com.itxinfei.insurance.insurance.dto;

import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
/**
 * @Description：初筛结果
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class InsuranceSievingVO extends BaseVO {

    @Builder
    public InsuranceSievingVO(Long id,String dataState,String name,String sicksName,String sicksKey,Boolean result,Integer sortNo){
        super(id, dataState);
        this.name=name;
        this.sicksName=sicksName;
        this.sicksKey=sicksKey;
        this.result=result;
        this.sortNo=sortNo;
    }

        private String name;

        private String sicksName;

        private String sicksKey;

        private Boolean result;

        private Integer sortNo;

        private String[] checkedIds;
}
