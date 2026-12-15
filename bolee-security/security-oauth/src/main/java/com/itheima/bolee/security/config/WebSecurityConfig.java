package com.itheima.bolee.security.config;

import com.itheima.bolee.framework.commons.properties.SecurityConfigProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.autoconfigure.security.servlet.EndpointRequest;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;

import java.util.List;

/**
 * 支持 web 的权限配置（Spring Security 7）。
 *
 * <p>WebSecurityConfigurerAdapter 已在 Security 6/7 移除，改为声明 SecurityFilterChain
 * 与 DaoAuthenticationProvider。</p>
 */
@Configuration
@EnableWebSecurity
@EnableConfigurationProperties(SecurityConfigProperties.class)
public class WebSecurityConfig {

    @Autowired
    private SecurityConfigProperties securityConfigProperties;

    @Autowired
    private UserDetailsService oauth2UserDetailsService;

    @Autowired
    private AuthenticationEntryPoint authenticationEntryPoint;

    /**
     * BCrypt 密码编码
     */
    @Bean
    public BCryptPasswordEncoder bcryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * 指定用户明细查询及密码处理者
     */
    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(oauth2UserDetailsService);
        provider.setPasswordEncoder(bcryptPasswordEncoder());
        return provider;
    }

    /**
     * 认证管理器
     */
    @Bean
    public AuthenticationManager authenticationManager() {
        return new ProviderManager(List.of(daoAuthenticationProvider()));
    }

    /**
     * 过滤器链定义
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        String[] ignoreUrls = securityConfigProperties.getIgnoreUrl().toArray(new String[0]);
        http
            .csrf(AbstractHttpConfigurer::disable)
            .cors(cors -> { })
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(registry -> registry
                // 站点请求放行
                .requestMatchers(EndpointRequest.toAnyEndpoint()).permitAll()
                // 忽略配置放行
                .requestMatchers(ignoreUrls).permitAll()
                // 其他请求都需要校验
                .anyRequest().authenticated())
            .exceptionHandling(handling -> handling.authenticationEntryPoint(authenticationEntryPoint));
        return http.build();
    }
}