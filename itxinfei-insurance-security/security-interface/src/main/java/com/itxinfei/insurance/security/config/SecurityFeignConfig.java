package com.itxinfei.insurance.security.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

/**
 * @ClassName DictFenginConfig.java
 * @Description feign的最优化配置
 */
@EnableFeignClients(basePackages = "com.itxinfei.insurance.security.feign")
@Configuration
public class SecurityFeignConfig {
}
