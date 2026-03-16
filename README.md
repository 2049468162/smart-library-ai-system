# 智能图书馆系统（上传版本）

这是一个基于 Vue3 + Spring Boot 的智能图书馆管理系统，包含前后端两个项目：

- `smart-lib-system-web`：前端管理与读者界面
- `smart-lib-system-server`：后端接口与业务服务

主要平台：

- Web 管理端（管理员）
- Web 读者端（用户借阅、查询）
- 后端 API 服务（提供数据与业务能力）

## 如何运行（简版）

1. 准备环境
   - JDK 17+
   - Node.js 16+
   - MySQL 8+

2. 配置后端数据库与密钥
   - 打开 `smart-lib-system-server/src/main/resources/application.yml`
   - 修改：
     - `spring.datasource.username`
     - `spring.datasource.password`
     - `llm.doubao.api-key`

3. 启动后端
   - 进入 `smart-lib-system-server`
   - 执行：`mvnw.cmd spring-boot:run`

4. 启动前端
   - 进入 `smart-lib-system-web`
   - 执行：`npm install`
   - 执行：`npm run serve`

默认访问地址：

- 前端：http://localhost:8087
- 后端：http://localhost:8080
