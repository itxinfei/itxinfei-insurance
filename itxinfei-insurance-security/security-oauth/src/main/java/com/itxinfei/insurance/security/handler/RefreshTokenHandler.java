package com.itxinfei.insurance.security.handler;

import com.itxinfei.insurance.framework.commons.dto.security.UserVO;

import java.security.Principal;
import java.util.Map;

/**
 * @ClassName RefreshTokenHandler.java
 * @Description 刷新令牌处理
 */
public interface RefreshTokenHandler {

    /***
     * @description 刷新令牌
     * @return
     */
    public UserVO refreshToken(Principal principal, Map<String, String> parameters);
}
