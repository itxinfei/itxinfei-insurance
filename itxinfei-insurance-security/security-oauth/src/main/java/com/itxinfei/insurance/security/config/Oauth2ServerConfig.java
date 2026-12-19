package com.itxinfei.insurance.security.config;

import com.alibaba.fastjson.JSONObject;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.enums.security.AuthEnum;
import com.itxinfei.insurance.framework.commons.properties.SecurityConfigProperties;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.web.AuthenticationEntryPoint;

import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyStore;
import java.security.PrivateKey;

/**
 * 授权服务基础配置。
 *
 * <p>Spring Security 7 已移除旧 spring-security-oauth2 授权服务器，令牌签发改由
 * {@link com.itxinfei.insurance.security.token.JwtTokenService} 完成（RS256 + itxinfei.jks），
 * 本类只保留密钥对与认证异常响应等公共 Bean。</p>
 */
@Slf4j
@Configuration
@EnableConfigurationProperties(SecurityConfigProperties.class)
public class Oauth2ServerConfig {

    private static final String KEY_STORE = "itxinfei.jks";
    private static final String KEY_ALIAS = "itxinfei";
    private static final char[] KEY_PASSWORD = "shuwenqi".toCharArray();

    /**
     * 从 classpath 下的密钥库中获取密钥对（公钥 + 私钥）
     */
    @Bean
    public KeyPair keyPair() {
        try {
            ClassPathResource resource = new ClassPathResource(KEY_STORE);
            KeyStore keyStore = KeyStore.getInstance("JKS");
            keyStore.load(resource.getInputStream(), KEY_PASSWORD);
            return new KeyPair(keyStore.getCertificate(KEY_ALIAS).getPublicKey(),
                    (PrivateKey) keyStore.getKey(KEY_ALIAS, KEY_PASSWORD));
        } catch (Exception e) {
            throw new IllegalStateException("加载 " + KEY_STORE + " 失败", e);
        }
    }

    /**
     * 自定义认证异常响应数据
     */
    @Bean
    public AuthenticationEntryPoint authenticationEntryPoint() {
        return (request, response, e) -> {
            response.setStatus(HttpStatus.OK.value());
            response.setHeader(HttpHeaders.CONTENT_TYPE,
                    MediaType.APPLICATION_JSON_VALUE + ";charset=" + StandardCharsets.UTF_8.name());
            response.setHeader("Access-Control-Allow-Origin", "*");
            response.setHeader("Cache-Control", "no-cache");
            ResponseResult<Boolean> responseWrap = ResponseResultBuild.build(AuthEnum.NEED_LOGIN, false);
            String result = JSONObject.toJSONString(responseWrap);
            response.getWriter().print(result);
            response.getWriter().flush();
        };
    }
}