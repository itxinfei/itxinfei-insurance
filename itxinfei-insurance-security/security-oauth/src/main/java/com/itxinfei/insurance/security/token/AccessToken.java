package com.itxinfei.insurance.security.token;

import java.util.HashMap;
import java.util.Map;

/**
 * 访问令牌对象。
 *
 * <p>Spring Security 7 已移除 spring-security-oauth2（旧授权服务器），本类为兼容原有登录链路
 * 的轻量令牌载体，字段与旧 {@code OAuth2AccessToken} 对齐。</p>
 */
public class AccessToken {

    /** 令牌值（RS256 JWT） */
    private String value;

    /** 有效期（秒） */
    private long expiresIn;

    /** 刷新令牌 */
    private RefreshToken refreshToken;

    /** 令牌增强信息（用户、角色、数据权限等） */
    private Map<String, Object> additionalInformation = new HashMap<>(16);

    public AccessToken() {
    }

    public AccessToken(String value, long expiresIn, RefreshToken refreshToken) {
        this.value = value;
        this.expiresIn = expiresIn;
        this.refreshToken = refreshToken;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public long getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(long expiresIn) {
        this.expiresIn = expiresIn;
    }

    public RefreshToken getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(RefreshToken refreshToken) {
        this.refreshToken = refreshToken;
    }

    public Map<String, Object> getAdditionalInformation() {
        return additionalInformation;
    }

    public void setAdditionalInformation(Map<String, Object> additionalInformation) {
        this.additionalInformation = additionalInformation == null ? new HashMap<>(16) : additionalInformation;
    }

    public String getTokenType() {
        return "bearer";
    }

    public String getScope() {
        return "";
    }
}