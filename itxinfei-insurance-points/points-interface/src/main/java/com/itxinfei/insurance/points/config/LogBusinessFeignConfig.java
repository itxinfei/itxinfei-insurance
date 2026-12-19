package com.itxinfei.insurance.points.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

/**
 * @ClassName DictFenginConfig.java
 * @Description feign的最优化配置
 */
@EnableFeignClients(basePackages = "com.itxinfei.insurance.points.feign")
@Configuration
public class LogBusinessFeignConfig {
}
