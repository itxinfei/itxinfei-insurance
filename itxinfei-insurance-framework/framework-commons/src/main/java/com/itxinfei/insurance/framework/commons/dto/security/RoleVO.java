package com.itxinfei.insurance.framework.commons.dto.security;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @Description：角色表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class RoleVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public RoleVO(Long id, String dataState, String roleName, String label, Integer sortNo, String remark, String[] checkedResourceNos, String[] checkedDeptNos, Long userId, String dataScope, String companyNo) {
        super(id, dataState);
        this.roleName = roleName;
        this.label = label;
        this.sortNo = sortNo;
        this.remark = remark;
        this.checkedResourceNos = checkedResourceNos;
        this.checkedDeptNos = checkedDeptNos;
        this.userId = userId;
        this.dataScope = dataScope;
        this.companyNo = companyNo;
    }

        private String roleName;

        private String label;

        private Integer sortNo;

        private String remark;

        private String[] checkedResourceNos;

        private String[] checkedDeptNos;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long userId;

        private String dataScope;

        private String companyNo;

}
