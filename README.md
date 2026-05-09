# 遛狗接单小程序

基于 Vue 3 + Spring Boot 的遛狗接单平台，采用简洁清爽的 UI 风格。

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

### 2. 发布订单模块
- 填写宠物信息（名字、类型、品种、年龄、性别、体重）
- 填写服务地址
- 选择遛狗日期和时间
- 设置服务时长和酬金
- 添加备注信息

### 3. 接单大厅模块
- 查看所有待接订单
- 订单卡片展示详细信息
- 一键接单功能

### 4. 订单管理模块
- 我的发布：查看自己发布的订单
- 我的接单：查看自己承接的订单
- 订单状态：待接单、进行中、已完成、已取消
- 取消订单/确认完成

### 5. 消息通知模块
- 系统消息推送
- 订单状态变更通知
- 消息已读/全部已读

## 测试账号

| 手机号 | 密码 | 昵称 |
|--------|------|------|
| 13800138000 | 123456 | 小明 |
| 13800138001 | 123456 | 小红 |

## 快速启动

### 后端启动

```bash
cd backend
mvn spring-boot:run
```

后端服务启动在 `http://localhost:8082`

### 前端启动

```bash
cd frontend
npm install
npm run dev
```

前端服务启动在 `http://localhost:5173`

## 数据库

系统使用 H2 内存数据库，启动时会自动执行 `schema.sql` 初始化数据。

H2 控制台：`http://localhost:8082/h2-console`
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
