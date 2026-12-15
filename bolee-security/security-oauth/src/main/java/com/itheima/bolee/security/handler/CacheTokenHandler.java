package com.itheima.bolee.security.handler;

import com.itheima.bolee.framework.commons.dto.security.UserVO;
import com.itheima.bolee.security.token.AccessToken;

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
