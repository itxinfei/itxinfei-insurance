package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：保批信息
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_insurance_approve_detail")
public class InsuranceApproveDetail extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public InsuranceApproveDetail(Long id,String dataState,Long approveId,String type,String changeFieldKey,String title,String label,String modifyCont,String modifyReason,String approveTime,Integer sortNo){
        super(id, dataState);
        this.approveId=approveId;
        this.type=type;
        this.changeFieldKey=changeFieldKey;
        this.title=title;
        this.label=label;
        this.modifyCont=modifyCont;
        this.modifyReason=modifyReason;
        this.approveTime=approveTime;
        this.sortNo=sortNo;
    }

        private Long approveId;

        private String type;

        private String changeFieldKey;

        private String title;

        private String label;

        private String modifyCont;

        private String modifyReason;

        private String approveTime;

        private Integer sortNo;

}
