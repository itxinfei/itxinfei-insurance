package com.itxinfei.insurance.file.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

/**
 * @ClassName DictFenginConfig.java
 * @Description feign的最优化配置
 */
@EnableFeignClients(basePackages = "com.itxinfei.insurance.file.feign")
@Configuration
public class FileFeignConfig {
}
