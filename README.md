<p align="center"><img src="docs/brand/banner.png" alt="心飞保险 · ITXINFEI INSURANCE" width="100%"/></p>

<h1 align="center">心飞保险</h1>

<p align="center">
  <b>互联网保险平台微服务工程：运营后台 / 代理人端 / 用户端三端，投保、保单、理赔、规则引擎拆成独立服务</b><br/>
  12 个 Maven 模块、14 个启动服务，Spring Boot 4.0.10 + Spring Cloud 2025.1.5 + Spring Cloud Alibaba 2025.1.0.0，内置保险规则引擎 itxinfei-insurance-rule
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-insurance/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-insurance/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-insurance/demo/agent/"><b>🧑‍💼 代理人端演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-insurance/demo/app/"><b>📱 用户端演示</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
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

<p align="center"><sub>演示站为静态 mock 数据，不对接真实后端；入口访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），演示账号 <code>admin / demo123456</code> 已预填，各端登录页直接点「登录」即可。完整后端需按「启动命令」本地部署。GitHub Pages 为备用镜像。</sub></p>

---

### 痛点与解法

| 你关心的 | 这套怎么解 |
|---|---|
| 投保、保单、理赔各系统割裂，体验差 | 一个平台走完购买 → 投保 → 保单管理 → 在线理赔 |
| 单体应用变更难，跟不上业务每天变 | 按敏捷 / 解耦 / 复用原则拆成多个小服务 |
| 风控与个性化定价靠人工 | 大数据 + 规则引擎做风险评估，匹配更精准的保险方案 |
| 通用能力每个业务重复造 | 抽离加密、鉴权、消息、支付、字典等通用基础服务 |
| 服务多了注册配置混乱 | Nacos 统一管理注册与配置，Gateway 统一路由鉴权 |

### 一、背景概述及预演

#### 1、行业背景

![](docs/images/行业背景.PNG)

上述数据可以看出从2014开始保险的总体保费收入在逐年上升，并且中国的保险IT行业呈现稳定增长趋势：

- 数字化转型已成为保险行业的趋势，这为保险IT市场创造了巨大的机会：
- IT技术为保险公司提供了创新工具和支持，有助于提高业务效率和客户体验。

- 人工智能、大数据分析、规则引擎计算计算等先进技术的应用使保险公司能够更好地评估风险、优化产品，实现个性化定制

- 从2018年到2021年，保险IT市场投资规模增长了约128.4亿元，这表明行业在资本支持方面表现强劲。

- 平均复合增速为12.06%，显示了市场的持续健康发展。示着市场在未来依然有望保持增长。

#### 2、项目背景

在整个金融保险行业，保险IT行业是保险行业数字化转型的重要组成部分，涵盖了多个细分领域。其中包括传统保险业务系统，官方直销系统，专业中介代理平台，互联网保险平台，以及其他保险系统。

![](docs/images/项目背景.PNG)
《心飞保险》属于专业互联网保险平台，是一种在线服务平台，通过互联网技术和数据分析等手段，为用户提供方便快捷的保险服务。这些平台通常涵盖了整个保险业务流程，从产品购买、保单管理到理赔服务，旨在提高用户体验、降低交易成本、加强风险管理。

![](docs/images/功能介绍.PNG)

以下是《心飞保险》项目中功能介绍：

1. 在线购买和投保： 用户可以通过互联网平台方便地浏览、比较和购买各类保险产品，完成投保流程。
2. 个性化定制产品： 平台可能提供根据用户需求定制的保险产品，满足个性化的保险需求。
3. 数字化保单管理： 用户可以在平台上轻松管理和查看自己的保单信息，包括保单状态、保费支付等。
4. 在线理赔服务： 提供在线理赔服务，用户可以通过平台提交理赔申请、上传必要的文件和信息，加速理赔流程。
5. 风险评估和数据分析： 利用大数据和规则引擎技术对用户进行风险评估，提供更精准的保险方案。
6. 移动端应用支持： 提供移动端应用，方便用户随时随地进行保险业务的管理和操作。、
7. 数字化营销和推广： 利用数字化营销手段，通过社交媒体、搜索引擎等渠道推广保险产品，吸引更多用户。
8. 合作伙伴关系： 与其他互联网平台、金融机构等建立合作伙伴关系，拓展渠道，提供更全面的保险服务。

#### 3、项目预演


默认账号：admin@qq.com    密码：pass
![](docs/images/管理端演示地址.png)

默认账号：13800000000    默认验证码：123456
![](docs/images/用户端演示地址.png)

### 二、系统简介及环境搭建

#### 1、系统架构

任何一个比较完备的项目都会有其架构图，在架构图中可以清楚的了解到这个项目的全貌以及所使用的技术站，下图为《心飞保险》项目的架构图：

![](docs/images/项目架构图.png)

**代理服务：** 保险平台和保险销售平台通过的nginx反向代理带gateway网关

**路由处理：** gateway网关负责路由通用服务和业务服务，同时做数据埋点和网关权限校验

**服务治理：** gateway网关、通用服务、业务服务、seata服务的服务注册和配置都放入nacos中统一管理

**通用服务：** 抽离出加密安全、统一鉴权、消息系统、支付结算、配置存储、数据埋点、数字字典等基础微服务

**健康追踪：** Spring Boot Actuator 健康检查与监控，链路追踪可外接 SkyWalking 探针（Jenkins 属 CI 构建工具，不在运行时栈内）

**基础支持：** 在线文档knife4j、时序数据库influxDB、redisson缓存客户端、xxl-job计划任务、spring-cloud-stream

**外部服务：** 支付宝、微信支付、ocr、三方核保、批单、承保平台

#### 2、通用服务

一个成熟的软件公司其构建核心架构时，必然会构建通用服务也就是我们所说的基础架构，在构建时也必然会思考以下几个问题：

- 功能在现在或者将来能满足多少业务场景？
- 将来有新的业务出现，是不是能够复用？
- 或者说，需要做多大的调整才可以复用？

为了解决这些问题，我们通常在做设计时必须满足下列3个核心原则：

- **敏捷**   业务需求变化快，变更以天甚至更短的频率计算，一个单体大型应用，庞大的开发团队对单一应用的变更变得越来越困难。将大应用变为多个小的应用组合，才能适应外部的快速变化，实现业务的敏捷。
- **解耦**    随着业务的发展，业务系统之间的交互通常会变得越来越复杂。一个功能的修改可能会影响很多方面。只有将需要大量交互的功能独立，从应用中拆解出来，这样可以使得应用之间耦合度大幅下降。
- **复用**  一些公共的能力通过复用，大大提高了开发效率，避免了重复建设。同时使得数据和流程可以集中得以管理和优化。

下面为《心飞保险》项目使用到的一些基础服务，在开发项目前我们这边已经构建完成：

![](docs/images/基础服务.png)

这个项目除覆盖保险行业的核心业务外，也演示了如何把公共能力抽离成通用服务复用。

#### 3、项目模块

《心飞保险》也是基于Maven来构建的项目结构，下面来我们一起看下整个项目模块及关系，如下图所示：

![](docs/images/项目模块.png)

下面我们粗略的介绍一下各个模块的主要只能：

```
 ├── itxinfei-insurance-cloud                             # 项目模块父工程，统一管理JAR版本和插件内容
 │   ├── itxinfei-insurance-dict                          # 数字字典：其他功能用到的常用字段维护
 │   ├── itxinfei-insurance-file                           # 对象存储：支持OSS、七牛云的文件存储服务
 │   ├── itxinfei-insurance-framework                # 基础支持：缓存、消息中间件、分布式事务、线程池、脱敏、调度等支持
 │   ├── itxinfei-insurance-gateway                   # 网关路由：销售端、运营端、接口端网关路由
 │   ├── itxinfei-insurance-insurance                 # 保险业务：心飞保险主业务服务包括用户端和管理端
 │   ├── itxinfei-insurance-points                      # 数据埋点：数据采集、存储、分析
 │   ├── itxinfei-insurance-rule                         # 规则引擎：规则引擎的UI支持服务
 │   ├── itxinfei-insurance-security                    # 权限系统：基于oauth2.0的权限管理
 │   ├── itxinfei-insurance-sms                         # 短信服务：支持阿里云短信、简单短信、腾讯云短信的短信微服务
 │   ├── itxinfei-insurance-task                         # 计划监听：统一调度响应和监听
 │   ├── itxinfei-insurance-trade                       # 交易服务：支持支付宝、微信支付的多种场景的支付平台
 │   └──pom.xml
```

#### 4、环境搭建

各位小伙伴，通过上面我们介绍了下核心架构和项目模块，下面的我们来把项目跑起来，这里我们使用VMware虚拟机来构建我们的基本环境，VMware的安装我们不再去赘述，我们来梳理下整个环境搭建的步骤：

- 第一步：导入虚拟机镜像到VMware中，并配置好虚拟机网络环境
- 第二步：使用docker-compose构建基础组件，并验证各个服务启动情况
- 第三步：后端应用导入及服务启动
- 第四部：构建git项目代码管理
- 第五步：使用nginx反向代理服务器
- 第六步：配置本地host访问系统

#### 5、集成测试

knife4j是为Java MVC框架集成Swagger生成Api文档的增强解决方案,前身是swagger-bootstrap-ui，至于其集成过程这里就不在赘述。在《心飞保险》项目中使用knife4j来进行多模块测试：


![](docs/images/用户端测试.png)


![](docs/images/管理端测试.png)

## 技术栈

根 POM 统一基线：**Spring Boot 4.0.10 / JDK 25 / Spring Cloud 2025.1.5 / Spring Cloud Alibaba 2025.1.0.0**，Maven 多模块工程（根 `artifactId` 为 `itxinfei-insurance`，包名 `com.itxinfei.insurance`）。

| 层 | 选型 |
| --- | --- |
| 注册 / 配置中心 | Nacos Discovery + Nacos Config |
| 网关 | Spring Cloud Gateway（WebFlux），分 `gateway-app`（用户 / 代理人端）与 `gateway-mgt`（运营端） |
| 服务调用 / 负载均衡 | OpenFeign + Spring Cloud LoadBalancer |
| 分布式事务 | Seata（`framework-seata`） |
| 消息 | RabbitMQ + Spring Cloud Stream（`framework-rabbitmq`） |
| 持久层 | MyBatis-Plus（`mybatis-plus-spring-boot4-starter`）+ MySQL + Druid 连接池 |
| 缓存 | Redis（`framework-redis`）+ Redisson |
| 时序数据 | InfluxDB（`framework-influxdb`，埋点 / 监控指标） |
| 任务调度 | XXL-Job（`itxinfei-insurance-task`：task-job 调度 + task-listener 监听） |
| 接口文档 | Knife4j（`framework-knife4j-web/gateway`）+ springdoc-openapi |
| 安全认证 | Spring Security OAuth2（授权服务器 `security-oauth` + 资源服务器） |
| 对象存储 | 阿里云 OSS + 七牛云（`itxinfei-insurance-file`） |
| 短信 | 阿里云短信 dysmsapi + 多渠道短信服务（`itxinfei-insurance-sms`） |
| 监控 | Spring Boot Actuator；链路追踪可按探针方式接入 SkyWalking（pom 未直接引入） |

> 原始架构图中的 SkyWalking / Jenkins 属于外部探针与 CI 工具，不在运行时 Maven 依赖内；运行时服务治理以 Nacos / Gateway / Seata / Actuator 为准。

## 关键数字

以下来自上文功能清单、系统架构与根 `pom.xml` 的模块声明，是工程结构统计，不是性能压测数据：

- **8 项核心功能**：在线投保、个性化定制、保单管理、在线理赔、风险评估、移动端、数字营销、合作伙伴
- **12 个 Maven 模块**：dict / framework / file / points / trade / security / sms / task / insurance / gateway / httpclient / rule（规则引擎）
- **基础服务与中间件**：Nacos / Gateway / Seata / RabbitMQ / InfluxDB / Redis + Redisson / XXL-Job / Knife4j，支付宝 / 微信支付 / OCR / 核保 / 批单 / 承保等外部对接（SkyWalking 为可选探针，未入 Maven 依赖）

## 启动命令

后端为多模块 Maven 工程，按基础设施 → 通用服务 → 业务服务顺序启动：

```bash
mvn clean install     # 根目录构建所有模块
# 起 Nacos / Seata / Redis / MySQL 后，依次启动 itxinfei-insurance-gateway 与各 itxinfei-insurance-* 服务
# 前端由 Nginx 反向代理，本地需配 host 访问
```

启动 `security-oauth`（授权服务）前需设置密钥库口令环境变量，代码里不再内置默认值：

```bash
export ITXINFEI_KEYSTORE_PASSWORD=<密钥库口令>
```

未设置时启动会直接报 `IllegalStateException: 未设置环境变量 ITXINFEI_KEYSTORE_PASSWORD`。

## 界面截图

> 以下为仓库自带在线演示站（`docs/demo/`，静态演示数据，不对接真实后端）的真实运行截图，2026-12-15 用 Chrome 实拍，未做修饰。

<div align="center">
<img src="docs/screenshots/demo-admin.png" alt="运营后台 · 工作台" width="100%">
</div>

<p align="center"><sub>运营后台 · 工作台</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-narrow-01.png" alt="运营后台 · 1024 窄屏适配" width="100%">
</div>

<p align="center"><sub>运营后台 · 1024 窄屏适配</sub></p>

<div align="center">
<img src="docs/screenshots/demo-login.png" alt="运营后台 · 登录页" width="100%">
</div>

<p align="center"><sub>运营后台 · 登录页</sub></p>

<div align="center">
<img src="docs/screenshots/demo-portal.png" alt="演示入口页" width="100%">

<p align="center"><sub>以上截图取自在线演示环境（全假数据，非生产实例）</sub></p>
</div>

<p align="center"><sub>演示入口页</sub></p>

## 边界

- 这是互联网保险平台演示工程，演示账号（如 `13800000000`）为虚构号码，不连真实支付与核保平台。
- 未做生产级压测与安全审计，接真实业务前请自行补齐风控与合规验证。
- 文中行业数据引自公开行业报告，用于背景说明，非本项目实测指标。

## License

本项目基于 [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0) 开源，版权归属见根目录 [LICENSE](LICENSE)（Copyright (c) 2026 心飞为你飞 / itxinfei）。

规则引擎 `itxinfei-insurance-rule` 内嵌了开源项目 [URule](https://github.com/Bstek/urule)（作者 Jacky.gao，Apache-2.0）的源码并做了适配，相关文件头保留了原始版权声明，另加本项目版权行。

## 开源版与商业交付

> 本仓商业交付方案（模块划分、价格、工期、验收口径与常见问题）：[在线查看方案](docs/paid/商业交付方案-insurance.md)　|　[下载 Word 版](docs/paid/商业交付方案-insurance.docx)

Apache-2.0 开源，源码全给，自由改、自由商用，不收费。

这是可二次开发的演示工程：演示账号为虚构号码，不连真实支付与核保平台，也没做生产级压测与安全审计。它能给你的是完整的 12 模块 / 14 服务拆分，和一套可以改的规则引擎（itxinfei-insurance-rule）实现。

要变成真正承载业务的平台，我提供商业交付：

| 项目 | 开源版（本仓库） | 商业交付 |
| --- | --- | --- |
| 外部对接 | 演示数据，不连真实渠道 | 对接你的支付通道、短信、实名与保司 / 经纪接口，含联调与回调对账 |
| 规则 | 示例核保规则 | 按你的产品条款配置核保、费率、佣金规则，出规则清单与回归用例 |
| 合规 | 无 | 等保与监管要求由你方合规团队主导，我配合出技术材料：日志留存、权限审计、数据脱敏 |
| 部署 | 本地启动命令 | 容器编排与生产部署，含灰度与回滚方案 |
| 业务改造 | 自己改 | 投保 / 保单 / 理赔流程按你的条款与单证重做 |

常见合作方式：平台私有化部署、按险种做规则与流程定制、按年维护。

报价按模块算，不按仓库算。咨询写明「保险 商业咨询」，说清险种、渠道，以及是否已有保司接口文档。

## 联系

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- 微信公众号：心飞为你飞
- Gitee：[gitee.com/itxinfei/itxinfei-insurance](https://gitee.com/itxinfei/itxinfei-insurance)
