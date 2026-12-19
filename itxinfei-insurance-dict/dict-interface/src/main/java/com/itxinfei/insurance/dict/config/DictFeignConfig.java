package com.itxinfei.insurance.dict.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

/**
 * @ClassName DictFeignConfig.java
 * @Description feign的最优化配置
 */
@Configuration
@EnableFeignClients(basePackages = "com.itxinfei.insurance.dict")
public class DictFeignConfig {
}
