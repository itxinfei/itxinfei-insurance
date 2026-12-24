<p align="center"><img src="docs/brand/banner.png" alt="心飞保险 · ITXINFEI INSURANCE" width="100%"/></p>

<h1 align="center">心飞保险 · itxinfei-insurance</h1>

<p align="center">
  <b>互联网保险平台微服务工程：运营后台 / 代理人端 / 用户端三端，投保、保单、理赔、规则引擎拆成独立服务</b><br/>
  12 个 Maven 模块、14 个可部署服务，Spring Boot 4.0.10 + Spring Cloud 2025.1.5 + Spring Cloud Alibaba 2025.1.0.0，内置保险规则引擎 itxinfei-insurance-rule
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-insurance/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-insurance/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-insurance/demo/agent/"><b>🧑‍💼 代理人端演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-insurance/demo/app/"><b>📱 用户端演示</b></a>
</p>

<p align="center">
  <b>Cloudflare Pages</b>　
  <a href="https://itxinfei-insurance.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-insurance.pages.dev/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei-insurance.pages.dev/demo/agent/"><b>🧑‍💼 代理人端演示</b></a> ·
  <a href="https://itxinfei-insurance.pages.dev/demo/app/"><b>📱 用户端演示</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-insurance" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-insurance" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-insurance/releases">版本发布</a>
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

<p align="center"><b>简体中文</b> · <a href="README.en.md">English</a></p>

<p align="center"><sub>演示站为静态 mock 数据，不对接真实后端；入口访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），演示账号 <code>admin / demo123456</code> 已预填，各端登录页直接点「登录」即可。完整后端需按「快速启动」本地部署。GitHub Pages 为备用镜像。</sub></p>

---

> **⚠️ 先说清楚：克隆下来跑不起来是正常的**
>
> 本仓库只开放源码，不含建库脚本。数据库表结构与初始化数据随商业授权 / 私有化部署交付，克隆后启动连不上数据源属于预期现象，不是文件漏传。
>
> - **只想知道长什么样** → 点上面的演示地址，静态 mock 数据，不用装任何东西。
> - **要能真跑起来** → 拿预置虚拟机镜像（数据库、缓存、注册中心、消息队列全部配好，导入即用），或走私有化交付同时获取建库脚本。
> - **只想读代码、看架构** → 完全不受影响。
>
> 联系方式见文末。

## 60 秒看懂

心飞保险是一套**互联网保险业务的微服务教学 / 参考工程**：把投保、保单、理赔、规则引擎、交易、积分、短信、文件等能力拆成独立服务，通过双网关（C 端 / 管理端）与双业务形态（app / mgt）组织，覆盖运营后台、代理人端、用户端三类角色。

| 你关心的 | 心飞保险怎么解 |
| --- | --- |
| 投保、保单、理赔各系统割裂 | 一个工程内按业务域拆分服务，走投保 → 保单 → 理赔主链路 |
| 核保 / 风控规则写死在代码里 | 独立规则引擎模块 `itxinfei-insurance-rule`，规则与业务服务解耦 |
| C 端与后台权限、数据混在一起 | 双网关 + 双业务形态（insurance-app / insurance-mgt），隔离访问与数据范围 |
| 微服务工程太重、本地难跑 | 提供 14 个服务的本地端口表、Dockerfile 与中间件 compose，便于分服务启动 |

> **合规提示**：本项目仅用于学习与二次开发参考，**不接入真实保费、保单与理赔资金，不构成任何保险产品或投保建议**。保险经营属于持牌业务，生产上线须取得相应保险业务资质，并完成合规、安全与数据保护评估。

## 三条主线

1. **保险业务主线**：产品 / 投保 → 核保与规则引擎 → 保单生成 → 在线理赔 → 交易支付与积分 → 短信通知、文件存储等支撑能力。
2. **微服务平台主线**：Spring Cloud + Spring Cloud Alibaba 服务治理，双网关（gateway-app / gateway-mgt）、OAuth2 授权服务器（security-oauth）、Seata 分布式事务、XXL-Job 定时任务、RabbitMQ 消息、InfluxDB 时序存储、Elasticsearch 搜索等。
3. **多端演示与交付主线**：`docs/demo/` 提供运营后台 admin、代理人 agent、用户 app 三端静态演示，官网与演示站双轨发布到 GitHub Pages / Cloudflare Pages；CI 含后端编译工作流与演示站部署工作流，各服务附带 Dockerfile。

## 关键数字

以下为 2026-12-19 在本机对当前工作区的**结构与版本统计**（排除 `target/`、`node_modules/`；非压测数据）：

- **后端**：根 POM 聚合 **12 个 Maven 模块**，共 **1730 个 Java 文件**、**14 个 `@SpringBootApplication` 启动类**（命名为 `*Start.java`），mapper 目录 Java 约 **85** 个。
- **可部署服务**：**14 个**（dict / file / gateway-app / gateway-mgt / insurance-app / insurance-mgt / points / rule / security-oauth / security-web / sms / task-job / task-listener / trade），每个服务均带 Dockerfile。
- **本地端口**：13 个服务在 `application.yml` 中显式声明端口（7065–7080 段），`rule-web` 等部分配置可能由配置中心下发，详见「快速启动」端口表。
- **前端工程**：**0 个独立前端工程**（全仓无 `package.json`）；前端演示仅为 `docs/demo/` 下的静态 mock 页面。
- **数据库脚本**：**0 个 `.sql` 文件被 Git 跟踪**（仓库未随附建库脚本，需按实体与设计资料自行建库）。
- **演示与素材**：`docs/demo/` 提供 **admin / agent / app 三端**静态演示，`docs/screenshots/` 附 **4 张**截图，`docs/badges/` 提供 5 个本地技术徽章。
- **技术基线**：Spring Boot **4.0.10** / JDK **25** / Spring Cloud **2025.1.5** / Spring Cloud Alibaba **2025.1.0.0** / MyBatis-Plus（持久层，版本以依赖管理为准）。

## 为什么选它

- **保险业务域拆分完整**：投保、保单、理赔、规则引擎、交易、积分、短信、文件、字典、任务、安全等模块齐备，便于按域学习微服务拆分与协作。
- **C 端 / 管理端双形态**：`gateway-app` 与 `gateway-mgt` 双网关，`insurance-app` 与 `insurance-mgt` 双业务服务，面向用户与运营两类场景做访问隔离。
- **规则引擎独立成服务**：`itxinfei-insurance-rule` 单独部署（`RuleStart`），核保、风控等规则可与主业务解耦演进。
- **新基线且可编译**：根 POM 已升级到 Spring Boot 4.0.10 / JDK 25 / Spring Cloud 2025.1.5 / SCA 2025.1.0.0，本机 `mvn -DskipTests compile` 实测 **EXIT=0**。
- **开源协议清晰**：以 Apache-2.0 发布，可自由学习、修改与商用；另有可选商业交付方案（见 [docs/paid/](docs/paid/)）。
- **诚实标注缺口**：仓库未随附 SQL 与独立前端源码、仓内 compose 镜像版本偏旧，这些在「边界与限制」中明确说明，不夸大开箱即用程度。

## 界面预览

仓库自带在线演示站（`docs/demo/`，静态 mock 数据，不对接真实后端），`docs/screenshots/` 附有演示截图：

- 运营后台：[GitHub Pages](https://itxinfei.github.io/itxinfei-insurance/demo/admin/) · [Cloudflare](https://itxinfei-insurance.pages.dev/demo/admin/)
- 代理人端：[GitHub Pages](https://itxinfei.github.io/itxinfei-insurance/demo/agent/) · [Cloudflare](https://itxinfei-insurance.pages.dev/demo/agent/)
- 用户端：[GitHub Pages](https://itxinfei.github.io/itxinfei-insurance/demo/app/) · [Cloudflare](https://itxinfei-insurance.pages.dev/demo/app/)

> 演示站访问码统一为 `itxinfei`，演示账号 `admin / demo123456` 已预填；静态页面不连接真实后端，数据刷新后恢复初始状态。

## 系统架构

工程采用「**Spring Cloud 微服务 + 双网关 + 双业务形态**」结构，根 POM 聚合 12 个模块，可部署服务以 `*-web` / `*-app` / `*-mgt` 组织。

```text
itxinfei-insurance/
├── itxinfei-insurance-gateway        网关：gateway-app（C端，7068）/ gateway-mgt（管理端，7069）
├── itxinfei-insurance-insurance      保险核心：insurance-app（C端，7065）/ insurance-mgt（管理端，7066）
├── itxinfei-insurance-rule           保险规则引擎（RuleStart，独立服务）
├── itxinfei-insurance-security      安全：security-oauth（OAuth2 授权服务器，7078）/ security-web（7079）
├── itxinfei-insurance-trade          交易 / 支付（trade-web，7077）
├── itxinfei-insurance-points         积分（points-web，7080；test profile 7074）
├── itxinfei-insurance-sms            短信（sms-web，7073）
├── itxinfei-insurance-file           文件存储（file-web，7075）
├── itxinfei-insurance-dict           字典（dict-web，7071）
├── itxinfei-insurance-task           任务：task-job（7072）/ task-listener（7076）
├── itxinfei-insurance-framework     公共框架 / 配置
└── itxinfei-insurance-apache-httpclient  HTTP 客户端公共封装
```

- **访问链路**：C 端与管理端分别经 `gateway-app` / `gateway-mgt` 进入对应业务服务；`security-oauth` 提供 OAuth2 授权与令牌能力，`security-web` 承载安全相关 Web 接口。
- **服务治理**：基于 Spring Cloud 2025.1.5 与 Spring Cloud Alibaba 2025.1.0.0，配合 Nacos（注册 / 配置）、Sentinel（限流熔断）、OpenFeign（服务调用）等组件，具体坐标以各子模块 `pom.xml` 为准。
- **分布式能力**：Seata 处理跨服务事务，XXL-Job 承担定时任务，RabbitMQ 承担异步消息，InfluxDB 存储时序数据，Elasticsearch / Kibana 提供搜索与日志能力。
- **部署形态**：14 个服务均带 Dockerfile；根 `docker-compose.yml` 编排 MySQL、Nacos、Seata、RabbitMQ、XXL-Job、Redis、Sentinel、Elasticsearch、Kibana、Logstash、InfluxDB 等中间件（开发 / 历史版本，见边界说明）。
- **演示部署**：`docs/demo/` 为纯静态站，由 `.github/workflows/deploy-cf-pages.yml` 部署到 GitHub Pages / Cloudflare Pages；`.github/workflows/ci.yml` 在 push / PR 到 `master` 时执行后端 Maven 编译。

## 技术栈

| 类别 | 选型（以仓库 `pom.xml` / 配置实测为准） |
| --- | --- |
| 后端框架 | Spring Boot **4.0.10**、JDK **25**、Maven 多模块（12 模块 / 14 服务） |
| 微服务 | Spring Cloud **2025.1.5**、Spring Cloud Alibaba **2025.1.0.0**（Nacos / Sentinel / OpenFeign 等按子模块引入） |
| 持久层 | MyBatis-Plus（版本由依赖管理统一，以 `mvn dependency:tree` 为准）、MySQL、Druid 连接池 |
| 安全 | Spring Security + OAuth2（security-oauth 授权服务器） |
| 分布式 | Seata、XXL-Job、RabbitMQ、Redis |
| 搜索 / 时序 / 日志 | Elasticsearch + Kibana + Logstash、InfluxDB |
| 网关 | Spring Cloud Gateway（gateway-app / gateway-mgt 双网关） |
| 前端 | **本仓不含独立前端工程**；`docs/demo/` 为静态 mock 演示页 |
| 演示与部署 | 静态演示站、GitHub Pages + Cloudflare Pages、Dockerfile / docker-compose、GitHub Actions CI |

> 版本基线与仓库约定见 [AGENTS.md](AGENTS.md)；中间件运行版本以 `部署手册-中间件与数据.md` §2 与 192.168.20.88 实测为准。

## 快速启动

### 1. 环境准备

- JDK **25**、Maven 3.9+、MySQL、Redis、Nacos；按业务需要准备 RabbitMQ、Seata、XXL-Job、Elasticsearch、InfluxDB 等。
- 可先用根 `docker-compose.yml` 拉起中间件；其镜像已按部署手册 §2 对齐并全部钉死 tag（MySQL 8.4.13、Nacos v3.3.1、Redis 8.10.3、RabbitMQ 4.4.1、Seata 2.6.0、XXL-Job 3.5.0、ES/Kibana/Logstash 9.5.7）。唯一例外是 InfluxDB 保持 1.8.0：points-web 走 InfluxQL，而 v3 已移除该查询语言。**生产与运行态版本仍以部署手册 §2 和 192.168.20.88 实测为准。**

### 2. 初始化数据库

- **本仓未随附 SQL 建库脚本**（`git ls-files '*.sql'` 结果为 0，且 `.gitignore` 未忽略 sql）。需要依据各服务实体类、`docs/` 设计资料或外部部署资料自行建库、建表并初始化字典与配置；这是本地跑通的主要前置工作。

### 3. 配置并启动服务

- 各服务配置位于对应 `src/main/resources/application.yml`（部分含 `application-test.yml`），按环境修改 Nacos、数据源、Redis、消息队列等连接信息。
- 本地 `application.yml` 显式声明的端口如下（默认值，Nacos / 环境变量可覆盖）：

| 服务 | 本地端口 | 服务 | 本地端口 |
| --- | --- | --- | --- |
| insurance-app | 7065 | security-oauth | 7078 |
| insurance-mgt | 7066 | security-web | 7079 |
| gateway-app | 7068 | points-web | 7080（test 7074） |
| gateway-mgt | 7069 | sms-web | 7073 |
| dict-web | 7071 | file-web | 7075 |
| task-job | 7072 | task-listener | 7076 |
| trade-web | 7077 | rule-web | 本地 yml 未显式声明，以配置中心为准 |

- 编译（本机 2026-12-19 实测 `mvn -f pom.xml -DskipTests compile`，**EXIT=0**）：

```bash
mvn -f pom.xml -DskipTests compile
```

- 在 IDE 中分别运行各服务的 `*Start.java`（如 `InsuranceAppStart`、`GatewayAppStart`、`RuleStart` 等），或使用各服务目录下的 Dockerfile 构建镜像后启动。建议先启动 Nacos、MySQL、Redis 等基础依赖，再按网关 → 安全 → 业务服务的顺序联调。

### 4. 访问在线演示（无需本地后端）

打开 [GitHub Pages 演示站](https://itxinfei.github.io/itxinfei-insurance/) 或 [Cloudflare 镜像](https://itxinfei-insurance.pages.dev/)，输入访问码 `itxinfei`，使用 `admin / demo123456` 登录 admin / agent / app 各端。演示站为静态 mock，不连接本地后端。

## 文档与资源

- [项目官网（GitHub Pages）](https://itxinfei.github.io/itxinfei-insurance/) · [Cloudflare 镜像](https://itxinfei-insurance.pages.dev/)
- [docs/demo/](docs/demo/)：admin / agent / app 三端静态演示站源码。
- [docs/screenshots/](docs/screenshots/)：演示截图；[docs/badges/](docs/badges/)：本地技术徽章。
- [docs/paid/](docs/paid/)：商业交付方案目录。
- [docs/images/](docs/images/)：文档配图；[README.en.md](README.en.md)：English README。
- [AGENTS.md](AGENTS.md)：仓库结构、版本基线与协作约定；[CONTRIBUTING.md](CONTRIBUTING.md)：贡献流程。
- 仓库：[Gitee](https://gitee.com/itxinfei/itxinfei-insurance) · [GitHub](https://github.com/itxinfei/itxinfei-insurance) · [Releases](https://gitee.com/itxinfei/itxinfei-insurance/releases)。

## 边界与限制

- **保险业务合规红线**：本工程为教学 / 参考实现，不接入真实保费、保单与理赔资金，不提供保险产品、投保建议或理赔结论；保险经营须持牌，生产上线前必须完成资质、合规、数据安全与个人信息保护评估。
- **演示为静态 mock**：投保、核保、保单、理赔、规则引擎等在演示站均由模拟数据驱动；真实链路需部署全部微服务、中间件并完成联调。
- **仓库未随附 SQL 与独立前端源码**：数据库表结构需自行依据实体与设计资料准备；本仓不含 Vue / React 前端工程，`docs/demo/` 仅为静态演示页，不代表完整生产前端。
- **compose 已在 2026-12-24 与手册对齐**：根 `docker-compose.yml` 的中间件镜像已升到部署手册 §2 口径并钉死 tag（MySQL 8.4.13、Nacos v3.3.1、Redis 8.10.3、RabbitMQ 4.4.1、Seata 2.6.0、XXL-Job 3.5.0、ES/Kibana/Logstash 9.5.7），ES 9 补了单节点与安全层开关，Kibana 改用 `ELASTICSEARCH_HOSTS` 并修正容器内端口。遗留两项：InfluxDB 仍为 1.8.0（客户端依赖 InfluxQL，升 v3 会让积分统计失效）；Seata 的 `SEATA_IP` 仍是旧网段地址，需按实际环境核对。生产一律以 `部署手册-中间件与数据.md` 与 192.168.20.88 实测为准。
- **CI 注释存在历史残留**：`.github/workflows/ci.yml` 中一段注释称「仍是 Boot 2.7.10 / JDK 11、尚未升级」，但当前根 POM 已是 Spring Boot 4.0.10 / JDK 25、CI 的 `setup-java` 也为 25，且本机编译 EXIT=0；该注释为升级前遗留，以根 POM 与实际编译结果为准，后续可清理注释。
- **微服务联调成本高**：14 个服务依赖 Nacos、Seata、RabbitMQ、XXL-Job、ES、InfluxDB 等，本地完整启动与端到端联调需要较多中间件与配置；本 README 数字为结构统计，非压测结论。
- 生产部署前必须更换 compose 与配置中的默认口令、密钥，完成安全审计与最小权限配置。

## 开源版与商业交付

- 本仓源码以 **Apache-2.0** 协议开源（见 [LICENSE](LICENSE)），可自由学习、修改与商用，不收取授权费。
- 若需要在开源版基础上提供**部署上线、按保险业务定制、规则引擎改造、代运维或整体交付**，可参考 [docs/paid/](docs/paid/) 中的商业方案，或联系 [itxinfei@gmail.com](mailto:itxinfei@gmail.com) 获取报价与交付说明。

## 授权与联系

- 开源协议：[Apache-2.0](LICENSE)。
- 作者：心飞为你飞（itxinfei）。
- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- Gitee：[gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub：[github.com/itxinfei](https://github.com/itxinfei)
- 技术问题、Bug 反馈、合作与商业授权，均可通过邮箱联系。

## 常见问题（FAQ）

**1. 演示站怎么进？**
访问 [GitHub Pages](https://itxinfei.github.io/itxinfei-insurance/) 或 [Cloudflare 镜像](https://itxinfei-insurance.pages.dev/)，输入访问码 `itxinfei`，使用 `admin / demo123456` 登录 admin / agent / app 三端；演示数据为静态 mock，刷新后恢复初始状态。

**2. 为什么仓库里没有前端工程？**
本仓定位为**后端微服务工程**，全仓没有 `package.json`；`docs/demo/` 下是用于官网演示的静态 mock 页面，并非完整的 Vue / React 生产前端。如需管理后台或代理人 / 用户端前端，需另行开发或从对应前端仓库获取。

**3. 为什么没有 SQL 建库脚本？**
当前 Git 跟踪的 `.sql` 文件数为 0，且 `.gitignore` 未忽略 sql，说明仓库未随附数据库脚本。需要依据各服务实体类、`docs/` 设计资料或外部部署资料自行建库、建表并初始化字典数据。

**4. 14 个服务如何在本地启动？**
先启动 Nacos、MySQL、Redis 等基础中间件（可参考根 `docker-compose.yml`，镜像版本已按部署手册 §2 对齐并钉死 tag），再在 IDE 中分别运行各服务的 `*Start.java`，或用各服务 Dockerfile 构建启动；本地端口见「快速启动」端口表，部分配置由 Nacos 下发。建议按网关 → 安全 → 业务服务的顺序启动。

**5. 根目录 compose 里的镜像版本和部署手册差多少？**
2026-12-24 已对齐：MySQL 8.4.13、Nacos v3.3.1、Redis 8.10.3、RabbitMQ 4.4.1、Seata 2.6.0、XXL-Job 3.5.0、ES/Kibana/Logstash 9.5.7，全部钉死 tag。两处已知例外：InfluxDB 保持 1.8.0（points-web 用 InfluxQL，v3 不支持），Seata 的 `SEATA_IP` 仍是旧网段值待核对。生产与 192.168.20.88 运行态以 `部署手册-中间件与数据.md` §2 为准。

**6. `ci.yml` 注释说还是 Boot 2 / JDK 11，到底以哪个为准？**
以当前根 `pom.xml` 与实际编译为准：根 POM 继承 Spring Boot 4.0.10、`java.version=25`，CI 的 `setup-java` 为 25，本机 `mvn -DskipTests compile` 退出码为 0。`ci.yml` 中「Boot 2.7.10 / JDK 11」一段是升级前遗留注释，后续可清理。

**7. 这套系统能直接用于真实保险业务吗？**
不能直接作为生产保险系统。它是教学 / 参考工程，不接真实资金与保单，也不构成保险产品或投保建议；保险经营需持牌，并完成合规、安全、数据保护与运维体系建设。

## 参与贡献

欢迎提交 Issue 与 Pull Request。提交前请阅读：

- [CONTRIBUTING.md](CONTRIBUTING.md)：贡献流程与提交规范；
- [AGENTS.md](AGENTS.md)：仓库结构、版本基线与协作约定。

所有仓库主分支统一为 `master`；提交邮箱使用 `itxinfei@gmail.com`。提交代码前请确保本地编译通过（`mvn -DskipTests compile`），并避免提交 `target/` 等构建产物与本地配置、密钥。