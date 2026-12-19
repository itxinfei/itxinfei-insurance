package com.itxinfei.insurance.sms.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

/**
 * @ClassName DictFenginConfig.java
 * @Description feign的最优化配置
 */
@EnableFeignClients(basePackages = "com.itxinfei.insurance.sms")
@Configuration
public class SmsFeignConfig {
}
