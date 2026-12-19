package com.itxinfei.insurance.insurance.rule;

import com.itxinfei.insurance.insurance.dto.DoInsureVo;
import lombok.Data;

/**
 * AccessRuleDTO
 *
 * @describe: 准入规则DTO对象
 * @date: 2022/12/28 10:10
 */
@Data
public class AccessRuleDTO {

    /**
     * 传入对象
     */
    private DoInsureVo data;

    /**
     * 准入结论
     */
    private boolean falg;

    /**
     * 额外新增的钱
     */
    private Double addMoney;

    /**
     * 判断是否准入通过的方法
     *
     * @return
     */
    public boolean isAccess() {
        return this.falg;
    }

}
