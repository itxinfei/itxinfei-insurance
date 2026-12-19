package com.itxinfei.insurance.insurance.pojo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @Description：省心配流程保障配额记录
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_worry_free_safeguard_quota")
public class WorryFreeSafeguardQuota extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public WorryFreeSafeguardQuota(Long id, String dataState, String safeguards, Long medicalAmount, Long accidentAmount, Long dieAmount, Long seriousAmount, Long customerId, Integer sortNo) {
        super(id, dataState);
        this.safeguards = safeguards;
        this.medicalAmount = medicalAmount;
        this.accidentAmount = accidentAmount;
        this.dieAmount = dieAmount;
        this.seriousAmount = seriousAmount;
        this.customerId = customerId;
        this.sortNo = sortNo;
    }

        private String safeguards;

        @TableField("medicalAmount")
    private Long medicalAmount;

        @TableField("accidentAmount")
    private Long accidentAmount;

        @TableField("dieAmount")
    private Long dieAmount;

        @TableField("seriousAmount")
    private Long seriousAmount;

        private Long customerId;

        private Integer sortNo;

}
