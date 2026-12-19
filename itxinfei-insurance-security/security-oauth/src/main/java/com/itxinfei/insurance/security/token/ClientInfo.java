package com.itxinfei.insurance.security.token;

import lombok.Data;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Arrays;
import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 客户端注册信息（对应表 tab_client_details 一行）。
 */
@Data
public class ClientInfo {

    private static final BCryptPasswordEncoder ENCODER = new BCryptPasswordEncoder();

    private String clientId;

    private String clientSecret;

    private String resourceIds;

    private String scope;

    private String authorizedGrantTypes;

    private String webServerRedirectUri;

    private String authorities;

    private Integer accessTokenValidity;

    private Integer refreshTokenValidity;

    private String additionalInformation;

    private String autoapprove;

    /**
     * 校验客户端密钥：支持 {bcrypt}/$2 前缀的密文与明文两种存储方式（兼容历史数据）。
     */
    public boolean matchSecret(String rawSecret) {
        if (rawSecret == null) {
            return false;
        }
        if (clientSecret == null) {
            return true;
        }
        String stored = clientSecret.trim();
        if (stored.startsWith("$2a$") || stored.startsWith("$2b$") || stored.startsWith("$2y$")) {
            return ENCODER.matches(rawSecret, stored);
        }
        if (stored.startsWith("{bcrypt}")) {
            return ENCODER.matches(rawSecret, stored.substring("{bcrypt}".length()));
        }
        return stored.equals(rawSecret);
    }

    public Set<String> grantTypes() {
        return split(authorizedGrantTypes);
    }

    public Set<String> scopes() {
        return split(scope);
    }

    public int accessTokenValiditySeconds() {
        return accessTokenValidity == null || accessTokenValidity <= 0 ? 0 : accessTokenValidity;
    }

    public int refreshTokenValiditySeconds() {
        return refreshTokenValidity == null || refreshTokenValidity <= 0 ? 0 : refreshTokenValidity;
    }

    private Set<String> split(String value) {
        if (value == null || value.isBlank()) {
            return Collections.emptySet();
        }
        return Arrays.stream(value.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toSet());
    }
}