# Xinfei Insurance (itxinfei-insurance)

<p>
  <a href="https://gitee.com/itxinfei/itxinfei-insurance/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-insurance/badge/star.svg?theme=gvp" alt="star" /></a>
</p>

A microservices platform for internet insurance, covering the full flow from product purchase and policy management to online claims, with shared base services and a rule engine.

[中文文档](README.md)

## Features

Online purchase & underwriting, personalized products, digital policy management, online claims, risk assessment & analytics, mobile support, digital marketing, partner integration.

## Architecture

Nginx reverse proxy → Gateway (routing, data collection, auth) → general services & business services → Nacos (discovery & config) and Seata. Shared services cover encryption, auth, messaging, payment, config, dictionaries. Observability via SkyWalking and Jenkins.

## Tech Stack

Spring Boot / Spring Cloud (Gateway, Seata, Stream), Nacos, MyBatis-Plus, Redis / Redisson, InfluxDB, XXL-Job, Knife4j (Swagger), rule engine, Alipay / WeChat Pay / OCR integration.

## Modules

12 Maven modules: dict, framework, file, points, trade, security, sms, task, insurance, gateway, apache-httpclient, rule.

## Quick Start

```bash
mvn clean install
# Start Nacos / Seata / Redis / MySQL, then bolee-gateway and each bolee-* service.
# Front-end is served behind Nginx; configure local host access.
```

## License

Apache License 2.0. See [LICENSE](LICENSE).
