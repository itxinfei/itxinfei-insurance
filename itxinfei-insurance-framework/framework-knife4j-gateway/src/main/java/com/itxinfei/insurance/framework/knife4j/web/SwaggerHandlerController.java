package com.itxinfei.insurance.framework.knife4j.web;

import com.itxinfei.insurance.framework.knife4j.provider.GatewaySwaggerResourcesProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

/**
 * 网关侧文档资源接口（供 swagger-ui 或前端文档页拉取服务列表）。
 */
@RestController
@RequestMapping("/swagger-resources")
public class SwaggerHandlerController {

    private final GatewaySwaggerResourcesProvider swaggerResources;

    @Autowired
    public SwaggerHandlerController(GatewaySwaggerResourcesProvider swaggerResources) {
        this.swaggerResources = swaggerResources;
    }

    @GetMapping("")
    public Mono<ResponseEntity<List<Map<String, Object>>>> swaggerResources() {
        return Mono.just(new ResponseEntity<>(swaggerResources.get(), HttpStatus.OK));
    }
}
