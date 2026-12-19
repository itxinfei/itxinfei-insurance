package com.itxinfei.insurance.framework.commons.dto.security;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import com.itxinfei.insurance.framework.commons.validation.Create;
import com.itxinfei.insurance.framework.commons.validation.Update;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import java.util.Set;

/**
 * @Description：用户表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class UserVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public UserVO(Long id, String dataState, String companyNo, String username, String password, String nickName, String email, String clientId, String realName, String mobile, String sex, String remark, String openId, Set<String> roleVOIds, Set<DeptPostUserVO> deptPostUserVOs, Set<String> roleLabels, Set<String> resourceRequestPaths, String userToken, DataSecurityVO dataSecurityVO, String deptNo, String postNo, Long roleId, Boolean onlyAuthenticate) {
        super(id, dataState);
        this.companyNo = companyNo;
        this.username = username;
        this.password = password;
        this.nickName = nickName;
        this.email = email;
        this.clientId = clientId;
        this.realName = realName;
        this.mobile = mobile;
        this.sex = sex;
        this.remark = remark;
        this.openId = openId;
        this.roleVOIds = roleVOIds;
        this.deptPostUserVOs = deptPostUserVOs;
        this.roleLabels = roleLabels;
        this.resourceRequestPaths = resourceRequestPaths;
        this.userToken = userToken;
        this.dataSecurityVO = dataSecurityVO;
        this.deptNo = deptNo;
        this.postNo = postNo;
        this.roleId = roleId;
        this.onlyAuthenticate = onlyAuthenticate;
    }

        private String companyNo;

        private String username;

        private String password;

        private String nickName;

        private String email;

        private String clientId;

        private String realName;

        private String mobile;

        private String sex;

        private String remark;

        private String openId;

        private Set<String>  roleVOIds;

        private Set<DeptPostUserVO>  deptPostUserVOs;

        private Set<String> roleLabels;

        private Set<String> resourceRequestPaths;

        private String userToken;

        private DataSecurityVO dataSecurityVO;

        private String deptNo;

        private String postNo;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long roleId;

        private Boolean onlyAuthenticate ;

}
