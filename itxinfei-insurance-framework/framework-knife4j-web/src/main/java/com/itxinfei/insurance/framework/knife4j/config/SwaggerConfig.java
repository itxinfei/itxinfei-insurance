package com.itxinfei.insurance.framework.knife4j.config;

import com.itxinfei.insurance.framework.knife4j.properties.SwaggerConfigProperties;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 接口文档配置（springdoc-openapi）。
 *
 * <p>原 knife4j / springfox 方案仅支持 Spring Boot 2，Boot 4 已改用 springdoc，
 * 文档地址为 /swagger-ui/index.html。</p>
 */
@Configuration
@EnableConfigurationProperties(SwaggerConfigProperties.class)
public class SwaggerConfig {

    @Autowired
    SwaggerConfigProperties swaggerConfigProperties;

    @Bean
    public OpenAPI defaultOpenAPI() {
        return new OpenAPI().info(new Info()
            .title(swaggerConfigProperties.getTitle())
            .description(swaggerConfigProperties.getDescription())
            .version("1.0")
            .contact(new Contact()
                .name(swaggerConfigProperties.getContactName())
                .url(swaggerConfigProperties.getContactUrl())
                .email(swaggerConfigProperties.getContactEmail())));
    }

    @Bean
    public GroupedOpenApi defaultGroupedOpenApi() {
        GroupedOpenApi.Builder builder = GroupedOpenApi.builder().group("default");
        String path = swaggerConfigProperties.getSwaggerPath();
        if (path != null && !path.isBlank()) {
            builder.packagesToScan(path.split(","));
        } else {
            builder.pathsToMatch("/**");
        }
        return builder.build();
    }
}
