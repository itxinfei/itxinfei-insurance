package com.itxinfei.insurance.security.token;

/**
 * 刷新令牌对象（对齐旧 OAuth2RefreshToken 的取值语义）。
 */
public class RefreshToken {

    private String value;

    private long expiresIn;

    public RefreshToken() {
    }

    public RefreshToken(String value, long expiresIn) {
        this.value = value;
        this.expiresIn = expiresIn;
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
}