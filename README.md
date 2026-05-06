# 员工加班打车报销系统

一个完整的前后端分离项目，包含员工加班记录管理、报销申请流程审批等功能。

## 技术栈

### 后端
- Spring Boot 3.2.0
- MyBatis Plus
- MySQL 8
- JWT认证

### 前端
- Vue 3
- Element Plus UI
- Vue Router
- Pinia
- Axios
- Vite

## 项目结构

```
.
├── backend/                 # 后端项目
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/reimbursement/
│   │       │   ├── ReimbursementApplication.java  # 启动类
│   │       │   ├── controller/                     # 控制器层
│   │       │   ├── service/                        # 服务层
│   │       │   ├── mapper/                         # 数据访问层
│   │       │   ├── entity/                         # 实体类
│   │       │   ├── dto/                            # 数据传输对象
│   │       │   ├── util/                           # 工具类
│   │       │   └── config/                         # 配置类
│   │       └── resources/
│   │           ├── application.yml
│   ├── sql/                                        # 数据库脚本
│   └── pom.xml
├── frontend/                # 前端项目
│   ├── src/
│   │   ├── views/            # 页面组件
│   │   ├── layout/           # 布局组件
│   │   ├── router/           # 路由配置
│   │   ├── api/              # API接口
│   │   ├── stores/           # 状态管理
│   │   ├── utils/            # 工具函数
│   │   ├── App.vue
│   │   └── main.js
│   ├── index.html
│   ├── package.json
│   └── vite.config.js
└── README.md
```

## 功能说明

1. **登录功能**
   - 工号 + 验证码登录
   - 手机号 + 验证码登录
   - 登录后同步个人信息

2. **加班记录管理**
   - 新建加班记录（自动计算时长）
   - 查看加班记录列表
   - 查看加班记录详情

3. **报销申请管理**
   - 关联已审核通过的加班记录创建报销申请
   - 填写报销信息（金额、乘车信息等）
   - 上传凭证图片
   - 生成唯一报销单号
   - 查看报销申请详情
   - 撤销待审批的申请
   - 查看审批状态和驳回理由

## 快速开始

### 前置要求

- JDK 17+
- MySQL 8.0+
- Node.js 16+
- Maven 3.6+

### 启动步骤详解

#### 步骤1：初始化数据库

1. 确保MySQL服务已启动
2. 使用MySQL客户端执行数据库脚本：
   ```bash
   mysql -u root -p < backend/sql/schema.sql
   ```
   或在MySQL Workbench中直接打开并执行 `backend/sql/schema.sql`

3. 脚本会自动：
   - 创建名为 `reimbursement_db` 的数据库
   - 创建所需的5张表
   - 插入3个测试用户数据

#### 步骤2：配置后端

1. 打开 `backend/src/main/resources/application.yml`
2. 根据实际情况修改数据库连接信息：
   ```yaml
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/reimbursement_db?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai&useSSL=false
       username: root       # 改为你的MySQL用户名
       password: root       # 改为你的MySQL密码
   ```

#### 步骤3：启动后端服务

打开命令行，进入backend目录：

```bash
cd backend

# 编译并启动
mvn clean install
mvn spring-boot:run
```

等待启动完成，看到类似以下输出表示成功：
```
Started ReimbursementApplication in X.XXX seconds
```

后端服务将在 http://localhost:8080 启动

#### 步骤4：启动前端服务

打开新的命令行窗口，进入frontend目录：

```bash
cd frontend

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

等待启动完成，看到类似以下输出表示成功：
```
  VITE v5.x.x  ready in xxx ms

  ➜  Local:   http://localhost:3000/
```

前端服务将在 http://localhost:3000 启动

#### 步骤5：开始使用

1. 在浏览器中打开 http://localhost:3000
2. 使用测试账号登录（工号：001，验证码：任意6位数字）
3. 开始体验系统功能

### 常见问题

1. **后端启动失败**：检查MySQL是否启动、数据库连接配置是否正确
2. **前端无法访问后端API**：确保后端已启动，检查vite.config.js中的代理配置
3. **上传文件失败**：确保backend目录下有写入权限，会自动创建uploads目录

## 测试账号

系统已预置以下测试账号（测试环境验证码可使用任意6位数字）：

| 工号 | 姓名 | 手机号 | 角色 |
|------|------|--------|------|
| 001 | 张三 | 13800138001 | 普通员工 |
| 002 | 李四 | 13800138002 | 财务人员 |
| 003 | 王五 | 13800138003 | 部门审批人 |

### 测试流程建议

1. 使用工号 001 + 任意6位验证码（如123456）登录（张三）
2. 创建一条加班记录（填写日期、开始和结束时间）
3. 在数据库中将该加班记录状态改为 APPROVED，以便测试报销功能
4. 选择已审核的加班记录创建报销申请
5. 在报销详情页上传凭证图片
6. 在报销列表页可查看申请状态，可撤销待审批的申请

## 数据库表结构

- `sys_user` - 用户表
- `overtime_record` - 加班记录表
- `reimbursement_application` - 报销申请表
- `approval_record` - 审批记录表
- `notification` - 通知表

## API接口

### 认证接口
- `POST /api/auth/login` - 登录
- `POST /api/auth/send-code` - 发送验证码
- `GET /api/auth/user-info` - 获取当前用户信息

### 加班记录接口
- `GET /api/overtime/list` - 获取加班记录列表
- `GET /api/overtime/approved` - 获取已审核通过的加班记录列表
- `GET /api/overtime/{id}` - 获取加班记录详情
- `POST /api/overtime/create` - 创建加班记录

### 报销申请接口
- `GET /api/reimbursement/list` - 获取报销申请列表
- `GET /api/reimbursement/{id}` - 获取报销申请详情
- `POST /api/reimbursement/create` - 创建报销申请
- `POST /api/reimbursement/{id}/upload` - 上传凭证
- `POST /api/reimbursement/{id}/cancel` - 撤销报销申请

## 注意事项

1. 数据库密码请根据实际情况修改
2. 手机号验证码登录时，测试环境使用任意6位数字即可
3. 上传的文件会保存在 `uploads/receipts/` 目录下
4. 前端默认通过Vite代理访问后端API

## 开发说明

### 后端开发
- 使用MyBatis Plus提供的基础CRUD功能
- JWT token有效期默认24小时

### 前端开发
- 使用Element Plus组件库
- 状态管理使用Pinia
- 路由使用Vue Router 4

## 许可证

MIT License
