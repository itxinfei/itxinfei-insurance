<p align="center"><img src="docs/brand/banner.png" alt="ITXINFEI INSURANCE · internet insurance microservices" width="100%"/></p>

<h1 align="center">ITXINFEI Insurance</h1>

<p align="center">
  <b>An internet-insurance microservice platform: admin console, agent portal and user app as three clients, with underwriting, policy, claims and a rule engine split into independent services</b><br/>
  12 Maven modules and 14 boot services on Spring Boot 4.0.10 + Spring Cloud 2025.1.5 + Spring Cloud Alibaba 2025.1.0.0, including the insurance rule engine <code>itxinfei-insurance-rule</code>
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-insurance/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-insurance/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-insurance/demo/agent/"><b>💼 Agent Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-insurance/demo/app/"><b>📱 User App Demo</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-insurance.pages.dev/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei-insurance.pages.dev/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei-insurance.pages.dev/demo/agent/"><b>💼 Agent Demo</b></a> ·
  <a href="https://itxinfei-insurance.pages.dev/demo/app/"><b>📱 User App Demo</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-insurance" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-insurance" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-insurance/releases">Releases</a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-insurance/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-insurance/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-insurance/members"><img src="https://gitee.com/itxinfei/itxinfei-insurance/badge/fork.svg?theme=gvp" alt="fork"></a>
</p>

<p align="center">
  <img src="docs/badges/jdk.svg" alt="Java 25"/>
  <img src="docs/badges/spring-boot.svg" alt="Spring Boot 4.0.10"/>
  <img src="docs/badges/spring-cloud.svg" alt="Spring Cloud 2025.1.5"/>
  <img src="docs/badges/spring-cloud-alibaba.svg" alt="Spring Cloud Alibaba 2025.1.0.0"/>
  <img src="docs/badges/license.svg" alt="License Apache-2.0"/>
</p>

<p align="center"><a href="README.md">简体中文</a> · <b>English</b></p>

<p align="center"><sub>Demo sites use static mock data and do not connect to a real backend. Entry access code is <code>itxinfei</code> (same on Cloudflare and GitHub Pages); the demo account <code>admin / demo123456</code> is prefilled on every client login page — just click Sign in. Deploy the full backend locally following Quick start. GitHub Pages is the backup mirror.</sub></p>

---

## What is it

A microservice engineering project for an internet insurance platform, covering the full flow from product purchase and underwriting to policy management and online claims, with shared base services and a rule engine. The admin console, agent portal and user app are split from the insurance business, trade, rule and tracking capabilities, so changing one domain does not touch the whole application.

## Pain points → solutions

| Concern | How this project solves it |
| --- | --- |
| Purchase, policy and claims systems are siloed | One platform runs purchase → underwriting → policy management → online claims |
| A monolith is hard to change as business evolves | Split into multiple small services by agility / decoupling / reuse principles |
| Risk control and personalized pricing rely on manual work | Big data plus a rule engine for risk assessment and matching insurance plans |
| Common capabilities are rebuilt in every service | Encryption, auth, messaging, payment, dictionary and other base services are extracted |
| Registry and config become messy as services grow | Nacos for unified registry/config, Gateway for unified routing and auth |

## Module layout

The root Maven reactor declares **12 top-level modules** (54 `pom.xml` files including sub-modules), with **14 `@SpringBootApplication` entry classes**:

- **Business**: `itxinfei-insurance-insurance` (`insurance-app` for users/agents, `insurance-mgt` for admin), `itxinfei-insurance-rule` (rule-engine web service), `itxinfei-insurance-trade` (payment / trade), `itxinfei-insurance-points` (data tracking)
- **Platform & shared**: `itxinfei-insurance-gateway` (`gateway-app` + `gateway-mgt`), `itxinfei-insurance-security` (OAuth2 authorization server + resource server), `itxinfei-insurance-framework` (cache / MQ / Seata / thread-pool / desensitization / scheduling starters), `itxinfei-insurance-file` (OSS / Qiniu), `itxinfei-insurance-sms` (multi-channel SMS), `itxinfei-insurance-dict` (dictionary), `itxinfei-insurance-task` (`task-job` + `task-listener`), `itxinfei-insurance-apache-httpclient` (HTTP client helper)

> The root `artifactId` is `itxinfei-insurance` and the Java package is `com.itxinfei.insurance`.

## Tech stack

The root POM pins **Spring Boot 4.0.10 / JDK 25 / Spring Cloud 2025.1.5 / Spring Cloud Alibaba 2025.1.0.0**.

| Layer | Choice |
| --- | --- |
| Registry / config | Nacos Discovery + Nacos Config |
| Gateway | Spring Cloud Gateway (WebFlux), `gateway-app` + `gateway-mgt` |
| Calls / load balancing | OpenFeign + Spring Cloud LoadBalancer |
| Distributed transactions | Seata (`framework-seata`) |
| Messaging | RabbitMQ + Spring Cloud Stream (`framework-rabbitmq`) |
| Persistence | MyBatis-Plus (`mybatis-plus-spring-boot4-starter`) + MySQL + Druid |
| Cache | Redis (`framework-redis`) + Redisson |
| Time-series data | InfluxDB (`framework-influxdb`, tracking / metrics) |
| Scheduling | XXL-Job (`itxinfei-insurance-task`: job + listener) |
| API docs | Knife4j (`framework-knife4j-web/gateway`) + springdoc-openapi |
| Security | Spring Security OAuth2 (authorization server `security-oauth` + resource server) |
| Object storage | Aliyun OSS + Qiniu (`itxinfei-insurance-file`) |
| SMS | Aliyun dysmsapi + multi-channel SMS (`itxinfei-insurance-sms`) |
| Monitoring | Spring Boot Actuator; SkyWalking can be attached as a probe (not a Maven dependency) |

> SkyWalking / Jenkins in the original architecture diagram are an external probe and a CI tool, not runtime Maven dependencies; runtime governance is Nacos / Gateway / Seata / Actuator.

## Key numbers

Structure statistics measured from the repository (excluding `target/archive/node_modules`), not benchmark data:

- **12** top-level Maven modules in the root reactor (**54** `pom.xml` including sub-modules)
- **1730** Java files, **84** controllers, **86** mappers, **14** `@SpringBootApplication` entry classes
- **3** static demo clients under `docs/demo` (admin / agent / app)
- **0** SQL scripts in the repository (schema is managed externally); **3** test files; no frontend source tree (backend-only, the web demo is static mock data)
- Baseline: **JDK 25 / Spring Boot 4.0.10 / Spring Cloud 2025.1.5 / Spring Cloud Alibaba 2025.1.0.0**, Apache-2.0

## Quick start

The backend is a multi-module Maven project. Prepare Nacos, MySQL, Redis, RabbitMQ, Seata and InfluxDB as needed, then build and start in the order registry/config center → gateway → business services:

```bash
mvn clean install
# 1. Start Nacos (registry + config), MySQL, Redis, RabbitMQ, Seata, InfluxDB, XXL-Job
# 2. Start itxinfei-insurance-gateway (gateway-app / gateway-mgt)
# 3. Start itxinfei-insurance-insurance (insurance-app / insurance-mgt) and the other itxinfei-insurance-* services
```

Ports, Nacos namespaces and configuration live in each module's `src/main/resources/application*.yml`. The frontend is served behind Nginx; this repository is backend-only and `docs/demo` is static mock data. Requirements: JDK 25, Maven 3.9+.

## Screenshots

> Real screenshots of the bundled online demo (`docs/demo/`, static mock data, no real backend), captured with Chrome on 2026-12-15, unretouched.

<div align="center">
<img src="docs/screenshots/demo-admin.png" alt="Admin console · Dashboard" width="100%">
</div>

<p align="center"><sub>Admin console · Dashboard</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-narrow-01.png" alt="Admin console · 1024 narrow adaptation" width="100%">
</div>

<p align="center"><sub>Admin console · 1024 narrow adaptation</sub></p>

<div align="center">
<img src="docs/screenshots/demo-login.png" alt="Admin console · Login" width="100%">
</div>

<p align="center"><sub>Admin console · Login</sub></p>

<div align="center">
<img src="docs/screenshots/demo-portal.png" alt="Demo entry portal" width="100%">
</div>

<p align="center"><sub>Demo entry portal</sub></p>

## Limits

- A learning / secondary-development project; no production load test or security audit.
- Demo accounts such as `13800000000` are fictional; it does not connect to real payment or underwriting platforms.
- Industry figures in the background section come from public reports for context, not measured project metrics.
- SkyWalking and Jenkins are external probe / CI tools rather than Maven runtime dependencies; database schema SQL is not bundled in this repository.

## License

Apache-2.0, see [LICENSE](LICENSE).

## Contact

Technical questions, bug reports, cooperation and commercial licensing:

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ: 747011882 · QQ group: [661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- WeChat official account: 心飞为你飞 · scan to follow
- Gitee: [gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub: [github.com/itxinfei](https://github.com/itxinfei)
