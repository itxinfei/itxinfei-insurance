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

    /**
     * 从环境变量读取密钥库口令，不在代码里写死默认值。
     *
     * <p>未设置 {@code ITXINFEI_KEYSTORE_PASSWORD} 时抛异常并给出明确提示，
     * 避免本地起服务时用空口令或硬编码口令静默通过。</p>
     */
    private static char[] keyPassword() {
        String password = System.getenv("ITXINFEI_KEYSTORE_PASSWORD");
        if (password == null || password.isEmpty()) {
            throw new IllegalStateException("未设置环境变量 ITXINFEI_KEYSTORE_PASSWORD，无法加载 "
                    + KEY_STORE + "。请在启动 security-oauth 前设置该环境变量为密钥库口令。");
        }
        return password.toCharArray();
    }

    /**
     * 从 classpath 下的密钥库中获取密钥对（公钥 + 私钥）
     */
    @Bean
    public KeyPair keyPair() {
        try {
            char[] password = keyPassword();
            ClassPathResource resource = new ClassPathResource(KEY_STORE);
            KeyStore keyStore = KeyStore.getInstance("JKS");
            keyStore.load(resource.getInputStream(), password);
            return new KeyPair(keyStore.getCertificate(KEY_ALIAS).getPublicKey(),
                    (PrivateKey) keyStore.getKey(KEY_ALIAS, password));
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