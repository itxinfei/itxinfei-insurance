package com.itxinfei.insurance.framework.commons.dto.security;

import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import com.itxinfei.insurance.framework.commons.dto.file.FileVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @Description：客户表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CustomerVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public CustomerVO(Long id, String dataState, String username, String password, String nickName, String email,
                       String clientId, String realName, String mobile, String sex, String remark,String companyNo,
                       String[] checkedIds, String openId, String userToken, DataSecurityVO dataSecurityVO) {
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
        this.userToken = userToken;
        this.dataSecurityVO = dataSecurityVO;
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

        private String userToken;

        private DataSecurityVO dataSecurityVO;

        private List<FileVO> fileVOs;

}
