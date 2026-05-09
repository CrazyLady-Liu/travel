# 遛狗接单平台

一个全新开发的宠物服务平台，提供遛狗、宠物照顾等服务的发布和接单功能。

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

## 项目结构

```
DogWalkingPlatform/
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/dogwalking/
│   │   │   │   ├── config/           # 配置类
│   │   │   │   ├── controller/       # 控制器
│   │   │   │   ├── dto/              # 数据传输对象
│   │   │   │   ├── entity/           # 实体类
│   │   │   │   ├── mapper/           # MyBatis Mapper
│   │   │   │   └── service/          # 业务逻辑
│   │   │   └── resources/
│   │   │       ├── application.yml   # 配置文件
│   │   │       └── schema.sql        # 数据库初始化脚本
│   │   └── pom.xml
│   └──
└── frontend/
    ├── src/
    │   ├── api/                      # API 接口
    │   ├── layout/                   # 布局组件
    │   ├── router/                   # 路由配置
    │   ├── stores/                   # Pinia 状态管理
    │   ├── utils/                    # 工具函数
    │   ├── views/                    # 页面组件
    │   ├── App.vue
    │   └── main.js
    ├── index.html
    ├── package.json
    └── vite.config.js
```

## 功能模块

### 1. 用户认证
- 手机号密码登录
- 用户注册
- JWT 认证

### 2. 宠物管理
- 添加宠物信息
- 编辑宠物信息
- 删除宠物

### 3. 订单功能
- 发布订单（填写宠物信息、服务地址、时间、酬劳）
- 接单大厅（查看所有待接订单）
- 订单管理（我发布的、我接单的）
- 订单状态流转（待接单 → 进行中 → 已完成 / 已取消）

### 4. 消息通知
- 系统消息推送
- 未读消息提示
- 标为已读

### 5. 个人中心
- 查看个人信息
- 编辑个人信息
- 查看评分和完成订单数

## 快速开始

### 后端启动

```bash
cd backend
mvn spring-boot:run
```

后端服务启动在 `http://localhost:8080`

H2 控制台：`http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:dogwalking`
- 用户名: `sa`
- 密码: (留空)

### 前端启动

```bash
cd frontend
npm install
npm run dev
```

前端服务启动在 `http://localhost:5173`

## 测试账号

系统预置了以下测试账号：

| 手机号 | 密码 | 昵称 |
|--------|------|------|
| 13800138000 | 123456 | 小狗爱好者 |
| 13800138001 | 123456 | 猫咪铲屎官 |
| 13800138002 | 123456 | 宠物达人 |

## 数据库设计

### 用户表 (users)
- id: 主键
- phone: 手机号（唯一）
- password: 密码
- nickname: 昵称
- avatar: 头像
- gender: 性别
- address: 地址
- bio: 个人简介
- rating: 评分
- total_orders: 完成订单数

### 宠物表 (pets)
- id: 主键
- owner_id: 主人ID（外键）
- name: 宠物名字
- type: 宠物类型
- breed: 品种
- age: 年龄
- gender: 性别
- weight: 体重
- avatar: 宠物头像
- personality: 性格描述
- special_needs: 特殊需求

### 订单表 (orders)
- id: 主键
- publisher_id: 发布者ID（外键）
- taker_id: 接单者ID（外键）
- pet_id: 宠物ID（外键）
- title: 订单标题
- description: 订单描述
- address: 服务地址
- longitude: 经度
- latitude: 纬度
- service_date: 服务日期
- start_time: 开始时间
- duration: 服务时长（分钟）
- reward: 酬劳
- status: 状态（PENDING/IN_PROGRESS/COMPLETED/CANCELLED）
- publisher_remark: 发布者备注
- taker_remark: 接单者备注

### 通知表 (notifications)
- id: 主键
- user_id: 接收者ID（外键）
- type: 通知类型
- title: 标题
- content: 内容
- related_order_id: 关联订单ID
- is_read: 是否已读

## 特色功能

- 🎨 全新的遛狗主题 UI 设计
- 📱 响应式布局，支持移动端
- 🔐 JWT 安全认证
- 💬 实时消息通知
- 🐾 完善的宠物信息管理
- 📊 用户评分系统
