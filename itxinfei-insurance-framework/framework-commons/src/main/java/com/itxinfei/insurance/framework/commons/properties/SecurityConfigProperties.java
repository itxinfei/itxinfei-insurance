package com.itxinfei.insurance.framework.commons.properties;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

/**
 * @ClassName CoustomerSecurityProperties.java
 * @Description 忽略配置及跨域
 */
@Slf4j
@Data
@ConfigurationProperties(prefix = "itxinfei.framework.security")
@Configuration
public class SecurityConfigProperties {

    // 新建用户初始密码的兜底默认值：默认留空，真实值走配置 / 环境变量注入
    @Value("${itxinfei.framework.security:}")
    String passworddDfaule;

    List<String> ignoreUrl = new ArrayList<>();

    List<String> origins = new ArrayList<>();

    String loginPage;

    //令牌有效时间
    Integer accessTokenValiditySeconds = 3*24*3600;

    //刷新令牌有效时间
    Integer refreshTokenValiditySeconds= 7*24*3600;
}
