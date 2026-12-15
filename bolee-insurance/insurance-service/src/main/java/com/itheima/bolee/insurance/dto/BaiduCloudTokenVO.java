package com.itheima.bolee.insurance.dto;

import com.itheima.bolee.framework.commons.dto.basic.BaseVO;
import com.itheima.bolee.framework.commons.dto.file.FileVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * BaiduCloudTokenVO
 *
 * @author: wgl
 * @describe: 百度云Token对象
 * @date: 2022/12/28 10:10
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class BaiduCloudTokenVO extends BaseVO {

    @Builder
    public BaiduCloudTokenVO(Long id, String dataState,String refreshToken, String expiresIn, String accessToken,String sessionKey,String sessionSecret,String scope){
        super(id, dataState);
        this.refreshToken=refreshToken;
        this.expiresIn=expiresIn;
        this.accessToken=accessToken;
        this.sessionKey = sessionKey;
        this.sessionSecret = sessionSecret;
        this.scope = scope;
    }

        private String refreshToken;

        private String expiresIn;

        private String sessionKey;

        private String sessionSecret;
        private String accessToken;

        private String scope;

}