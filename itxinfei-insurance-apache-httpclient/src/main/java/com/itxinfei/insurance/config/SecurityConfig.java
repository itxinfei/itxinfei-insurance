package com.itxinfei.insurance.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * SecurityConfig
 *
 * @describe: 客户端秘钥配置
 * @date: 2022/12/28 10:10
 */
@ConfigurationProperties(prefix = "itxinfei.security")
@Data
public class SecurityConfig {

    /**
     * 客户appId
     */
    @Value("${itxinfei.security.client.appid}")
    private String appId;

    /**
     * 客户端私钥
     */
    @Value("${itxinfei.security.client.privateKey}")
    private String privateKey;

    /**
     * 服务端公钥
     */
    @Value("${itxinfei.security.server.publicKey}")
    private String publicKey;
}
