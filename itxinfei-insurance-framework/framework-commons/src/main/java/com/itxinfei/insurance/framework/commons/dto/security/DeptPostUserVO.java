package com.itxinfei.insurance.framework.commons.dto.security;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @Description：部门岗位用户关联表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class DeptPostUserVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public DeptPostUserVO(Long id, String dataState, Long userId, String deptNo, String postNo,String companyNo) {
        super(id, dataState);
        this.userId = userId;
        this.deptNo = deptNo;
        this.postNo = postNo;
        this.companyNo=companyNo;
    }

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long userId;

        private String deptNo;

        private String postNo;

        private String companyNo;

}
