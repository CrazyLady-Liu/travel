# 医疗预约系统

基于 Vue 3 + Spring Boot 的医疗预约系统，采用浅蓝色 + 白色的舒缓简洁 UI 风格。

## 技术栈

### 后端
- Spring Boot 3.2.0
- MyBatis
- H2 内存数据库
- Spring Security + JWT
- Lombok

### 前端
- Vue 3
- Vue Router
- Pinia
- Element Plus
- Axios
- Vite

## 功能模块

### 1. 用户登录模块
- 手机号 + 密码登录
- 用户注册
- 个人中心（查看/修改个人信息）

### 2. 预约挂号模块
- 选择科室
- 选择医生
- 日历选择就诊日期
- 选择时间段（上午/下午）
- 填写备注信息

### 3. 预约列表模块
- 查看我的预约
- 取消预约
- 查看预约详情

### 4. 医生管理模块（管理员）
- 医生信息的增删改查
- 医生排班管理

### 5. 数据管理模块（管理员）
- 预约记录查询
- 多条件筛选（用户、科室、医生、状态、日期范围）
- 预约详情查看

## 测试账号

| 角色 | 手机号 | 密码 |
|------|--------|------|
| 普通用户 | 13800138000 | 123456 |
| 管理员 | 13800138001 | 123456 |

## 快速启动

### 后端启动

```bash
cd backend
mvn spring-boot:run
```

后端服务启动在 `http://localhost:8081`

### 前端启动

```bash
cd frontend
npm install
npm run dev
```

前端服务启动在 `http://localhost:5173`

## 数据库

系统使用 H2 内存数据库，启动时会自动执行 `schema.sql` 初始化数据。

H2 控制台：`http://localhost:8081/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- 用户名: `sa`
- 密码: (留空)

## 项目结构

```
.
├── backend/
│   ├── src/main/java/com/example/reimbursement/
│   │   ├── config/          # 配置类
│   │   ├── controller/      # 控制器
│   │   ├── dto/             # 数据传输对象
│   │   ├── entity/          # 实体类
│   │   ├── mapper/          # MyBatis Mapper
│   │   ├── service/         # 业务逻辑
│   │   ├── util/            # 工具类
│   │   └── ReimbursementApplication.java
│   └── src/main/resources/
│       ├── application.yml  # 配置文件
│       └── schema.sql       # 数据库脚本
└── frontend/
    ├── src/
    │   ├── api/             # API 接口
    │   ├── layout/          # 布局组件
    │   ├── router/          # 路由配置
    │   ├── stores/          # Pinia 状态管理
    │   ├── utils/           # 工具函数
    │   ├── views/           # 页面组件
    │   ├── App.vue
    │   └── main.js
    └── package.json
```

## UI 风格

- 主色调：浅蓝色 (#1976d2)
- 背景色：#f0f8ff
- 简洁清爽的界面设计
- 舒缓的配色方案
