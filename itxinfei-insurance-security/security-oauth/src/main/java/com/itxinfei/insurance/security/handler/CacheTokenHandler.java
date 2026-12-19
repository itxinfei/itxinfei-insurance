package com.itxinfei.insurance.security.handler;

import com.itxinfei.insurance.framework.commons.dto.security.UserVO;
import com.itxinfei.insurance.security.token.AccessToken;

/**
 * @ClassName CacheTokenHandler.java
 * @Description 缓存token处理器
 */
public interface CacheTokenHandler {

    /***
     * @description 缓存token
     * @param oAuth2AccessToken
     * @return
     */
    UserVO cacheToken(AccessToken oAuth2AccessToken);

    /***
     * @description 缓存token
     * @param userVO 用户
     * @return
     */
    Boolean deleteToken(UserVO userVO);
}
