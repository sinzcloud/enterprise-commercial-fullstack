# 企业官网 + 商业增强后台系统完整版

完整可运行的商业项目模板，包含企业官网、管理后台、后端 API、权限体系、文件存储、CMS、AI 客服和数据可视化能力。仓库内是完整工程，不是补丁包。

## 项目组成

- `frontend`：Nuxt 3 企业官网
- `admin`：Vue 3 + Element Plus 管理后台
- `backend`：Spring Boot 3 API 服务
- `docker-compose.yml`：MySQL、MinIO 与全部应用的一键编排

## 功能清单

- 官网展示：首页、文章、案例、联系页
- 后台登录：JWT 认证
- 权限体系：RBAC 菜单权限 + 按钮权限
- 系统管理：用户、角色、菜单权限
- 内容管理：Banner、文章、案例
- 业务管理：咨询记录
- 文件管理：MinIO 文件上传与访问
- 审计能力：操作日志 / 审计日志
- AI 客服：支持 `mock`、DeepSeek、OpenAI
- 数据展示：仪表盘、大屏
- 部署方式：Docker Compose 一键启动

## 技术栈

### 前端官网

- Nuxt 3
- Vue 3
- Tailwind CSS

### 管理后台

- Vue 3
- Vite
- Element Plus
- ECharts

### 后端服务

- Java 17
- Spring Boot 3.3.5
- Spring Security
- MyBatis-Plus
- JWT
- Knife4j
- MinIO Java SDK

### 基础设施

- MySQL 8.4
- MinIO
- Docker Compose

## 快速启动

### 方式一：Docker 一键启动

```bash
docker compose up -d --build
```

Windows 也可以直接双击运行根目录下的 `start-docker.bat`。

### 默认访问地址

```text
官网：http://localhost:3000
后台：http://localhost:5173
后端：http://localhost:8080
接口文档：http://localhost:8080/doc.html
MinIO API：http://localhost:9000
MinIO 控制台：http://localhost:9001
```

### 默认账号

```text
后台账号：admin
后台密码：admin123

MinIO 账号：admin
MinIO 密码：minio123456

MySQL root：root
MySQL 密码：123456
```

## 本地开发

如果你不想走 Docker，也可以分别启动三个应用。

### 1. 启动基础依赖

需要先准备：

- MySQL 8.4
- MinIO
- Java 17
- Node.js 18+
- pnpm 9+

数据库初始化脚本位于：

```text
backend/src/main/resources/db/schema.sql
```

### 2. 启动后端

```bash
cd backend
mvn spring-boot:run
```

后端默认端口：

```text
http://localhost:8080
```

### 3. 启动官网前端

```bash
cd frontend
pnpm install
pnpm dev
```

官网默认端口：

```text
http://localhost:3000
```

### 4. 启动后台前端

```bash
cd admin
pnpm install
pnpm dev
```

后台默认端口：

```text
http://localhost:5173
```

## Docker 默认配置

`docker-compose.yml` 已内置以下关键配置：

- MySQL 端口：`3306`
- MinIO 端口：`9000 / 9001`
- 后端端口：`8080`
- 官网端口：`3000`
- 后台端口：`5173`
- 数据库名：`website_api`
- MinIO Bucket：`website`
- AI 默认提供商：`mock`

首次启动时，MySQL 会自动执行：

```text
backend/src/main/resources/db/schema.sql
```

用于初始化表结构、管理员账号、基础菜单与演示内容。

## AI 配置

默认使用 `mock` 模式，不需要 API Key，启动后即可直接体验后台 AI 客服页面。

### 切换到 DeepSeek

在 `docker-compose.yml` 的 `backend.environment` 中修改为：

```yaml
AI_PROVIDER: deepseek
AI_BASE_URL: https://api.deepseek.com
AI_MODEL: deepseek-chat
AI_API_KEY: your_api_key
```

### 切换到 OpenAI

```yaml
AI_PROVIDER: openai
AI_BASE_URL: https://api.openai.com
AI_MODEL: gpt-4o-mini
AI_API_KEY: your_api_key
```

修改后重新执行：

```bash
docker compose up -d --build
```

## 权限与审计说明

- 按钮权限存储在 `sys_menu` 表中，`menu_type = 2`
- 前端通过 `hasPerm('user:add')` 控制按钮显隐
- 后端通过 `@PreAuthorize("hasAuthority('user:add')")` 做接口鉴权
- 带 `@OperLog` 注解的接口会自动记录操作日志

## 常用命令

```bash
docker compose up -d --build
docker compose down
docker compose down -v
docker compose logs -f backend
docker compose ps
```

## 生产环境注意事项

正式部署前，至少应修改以下默认配置：

- `backend/src/main/resources/application.yml` 中的 JWT 密钥
- MySQL 默认密码
- MinIO 默认账号密码
- CORS 白名单
- AI 服务密钥
- 对外暴露的 API / MinIO 域名

如果要用于正式商用，建议再补充：

- HTTPS
- 独立对象存储域名
- 数据库备份策略
- 日志采集与告警
- CI/CD 发布流程

## 适用场景

- 企业官网 + 管理后台一体化项目
- 软件外包 / 交付型项目模板
- 中小团队快速搭建商业官网与 CMS 后台
- 需要权限、日志、文件、AI 客服能力的业务系统
