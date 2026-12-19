package com.itxinfei.insurance.framework.knife4j.provider;

import org.springframework.cloud.gateway.config.GatewayProperties;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.support.NameUtils;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 聚合各业务服务的 openapi 文档地址。
 *
 * <p>原实现基于 springfox 的 SwaggerResourcesProvider，Boot 4 下改为返回通用结构。</p>
 */
@Component
public class GatewaySwaggerResourcesProvider {

    public static final String API_URI = "v3/api-docs";

    private final RouteLocator routeLocator;

    private final GatewayProperties gatewayProperties;

    public GatewaySwaggerResourcesProvider(RouteLocator routeLocator, GatewayProperties gatewayProperties) {
        this.routeLocator = routeLocator;
        this.gatewayProperties = gatewayProperties;
    }

    public List<Map<String, Object>> get() {
        List<Map<String, Object>> resources = new ArrayList<>();
        List<String> routes = new ArrayList<>();
        routeLocator.getRoutes().subscribe(route -> routes.add(route.getId()));
        gatewayProperties.getRoutes().stream()
            .filter(routeDefinition -> routes.contains(routeDefinition.getId()))
            .forEach(route -> route.getPredicates().stream()
                .filter(predicateDefinition -> "Path".equalsIgnoreCase(predicateDefinition.getName()))
                .forEach(predicateDefinition -> {
                    String routeId = route.getId();
                    if (routeId.endsWith("swagger")) {
                        String location = predicateDefinition.getArgs()
                            .get(NameUtils.GENERATED_NAME_PREFIX + "0").replace("**", API_URI);
                        resources.add(swaggerResource(routeId, location));
                    }
                }));
        return resources;
    }

    private Map<String, Object> swaggerResource(String name, String location) {
        Map<String, Object> resource = new LinkedHashMap<>(4);
        resource.put("name", name);
        resource.put("url", location);
        resource.put("location", location);
        resource.put("swaggerVersion", "3.0");
        return resource;
    }
}
