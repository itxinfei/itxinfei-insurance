# 更新日志

本文件记录本仓库的版本变更。

## v0.1.1（2026-12-25）

### 修复

- fix: Seata TC 地址由失效旧网段改为参数化默认值（容器网络固定 IP）
- fix: 13 个服务 Dockerfile 由 openjdk:11-jdk 换成 eclipse-temurin:25-jre-jammy，补 tzdata，与 pom JDK25 对齐
- fix(analytics): 修复 GitHub Pages 云统计信标未加载

### 文档与维护

- docs: 官网与演示链接切换到 Cloudflare Pages
- chore: 补齐开源协作基建（CODEOWNERS / dependabot / 行为准则）
- docs(security): 新增安全策略，漏洞上报走邮箱而非 issue
- docs(readme): 开头点明克隆后跑不起来是正常的，避免重复提问
- build: 加 .mvn/jvm.config 抑制 lombok 在 JDK25 的 Unsafe 弃用告警
- docs: README 同步 compose 中间件对齐后的版本口径
- chore: compose 中间件按部署手册对齐并钉死 tag，ES9 补单节点与安全层配置
- style: 字体栈统一 Noto Sans SC 优先，清理商业字体声明
- style: 全站字体改用免费可商用的思源黑体（Noto Sans SC），清除商业字体声明
- refactor: commons-lang 2.6 迁移 commons-lang3
- chore: 去除整仓 -SNAPSHOT，版本转正式（规范禁止 SNAPSHOT）
- chore: 移除未使用的 ShardingSphere 依赖与空壳模块 framework-sharding-sphere
- chore(security): SCA 依赖版本对齐（httpcore5 5.4.3 / httpclient5 5.6.3 / commons-compress 1.28.0 / poi 6.0.0 / minio 8.6.0 / guava 33.7.2-jre / commons-io 2.22.0 / commons-beanutils 1.11.0 / commons-collections 3.2.2 / httpclient 4.5.14）+ 明文凭据改环境变量注入
- chore: .gitignore 补充 .env 本地配置忽略规则
- docs: 补 .github issue/PR 模板（+bug/feat/pr）


## v0.1.0（2026-12-20）

首个开源快照，此前开发过程未打 tag。

### 近期提交
- docs: 按九段模板统一 README 结构并核对技术栈与合规边界 - fix(itxinfei-insurance): 明文凭据改为环境变量注入 - refactor(itxinfei-insurance): 去第三方血统并品牌化为 itxinfei（代码标识/署名/资产） - ci(analytics): 新增 Cloudflare Pages 自动部署 workflow（docs 变更触发，dedupe 省额度） - feat(analytics): 官网接入 Cloudflare Web Analytics 双轨埋点 - docs: 价目表补充声明——模板参考价，非最终报价（2026-12-18） - docs: 商业交付方案价格整体上浮 30%，年维护最低 1.5 万（2026-12-18） - chore: 根 artifactId 对齐目录名（insurance） - docs(insurance): 商业交付方案补网页可读的 Markdown 版 - docs(insurance): 校准前端端数、里程碑周次与人天对齐
