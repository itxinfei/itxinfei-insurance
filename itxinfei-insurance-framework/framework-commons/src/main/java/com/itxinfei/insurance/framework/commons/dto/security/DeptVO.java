package com.itxinfei.insurance.framework.commons.dto.security;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @Description：部门表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class DeptVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public DeptVO(Long id, String dataState, String parentDeptNo, String deptNo, String deptName, Integer sortNo, Long leaderId, String[] checkedDeptNos, Long roleId, String companyNo) {
        super(id, dataState);
        this.parentDeptNo = parentDeptNo;
        this.deptNo = deptNo;
        this.deptName = deptName;
        this.sortNo = sortNo;
        this.leaderId = leaderId;
        this.checkedDeptNos = checkedDeptNos;
        this.roleId = roleId;
        this.companyNo = companyNo;
    }

        private String parentDeptNo;

        private String deptNo;

        private String deptName;

        private Integer sortNo;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long leaderId;

        private String[] checkedDeptNos;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long roleId;

        private String companyNo;

}
