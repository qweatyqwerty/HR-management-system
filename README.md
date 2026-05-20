# 企业人事管理系统（HR Management System）

> 基于 Vue 2 + Spring Boot 3 的前后端分离企业级后台管理系统。

## 项目演示

系统包含四大功能模块 + 一个待拓展模块：

| 模块                 | 功能描述                                                 |
| -------------------- | -------------------------------------------------------- |
| 📊**数据看板** | ECharts 图表可视化：部门人数分布、性别比例、年度入职趋势 |
| 👥**员工管理** | 员工信息的增删改查、多条件检索、分页、CSV 导入导出       |
| 🏢**部门管理** | 部门信息的增删改查、与员工数据联动                       |
| ➕**待拓展**   | 预留模块，可拓展为绩效考核、招聘管理、薪资管理等         |

## 技术栈

### 前端

- **Vue 2.7** + **Element UI 2.15** — UI 组件库
- **Vue Router 3** — 单页应用路由
- **ECharts 5** — 数据可视化图表
- **Vite 5** — 构建工具
- **Axios** — HTTP 请求

### 后端

- **Spring Boot 3.3.5** — Web 框架
- **MyBatis 3** — ORM 持久层
- **H2 数据库** — 内存数据库（零配置启动）
- **Apache Commons CSV** — CSV 导入导出

## 项目结构

```
├── backend/                     # Spring Boot 后端
│   ├── src/main/java/com/fukuryo/kikan/
│   │   ├── KikanApplication.java
│   │   ├── common/              # 通用工具、异常处理、返回模型
│   │   ├── config/              # CORS、消息转换配置
│   │   ├── controller/          # EmployeeMasterController、DepartmentMasterController
│   │   ├── dao/                 # EmployeeMapper、DepartmentMapper
│   │   ├── domain/vo/           # EmployeeTableVo、DepartmentTableVo
│   │   ├── model/               # Employee、Department 实体类
│   │   └── service/             # Service 接口与实现
│   └── src/main/resources/
│       ├── application.yml      # H2 数据库配置
│       ├── schema.sql           # 员工表 + 部门表
│       ├── data.sql             # 测试数据
│       └── mapper/              # MyBatis XML
├── frontend/                    # Vue 2 前端
│   ├── src/
│   │   ├── main.js              # 入口（Vue Router）
│   │   ├── App.vue
│   │   ├── router/index.js      # 路由配置
│   │   ├── layout/              # 布局组件（侧边栏 + Header）
│   │   ├── utils/               # axios 封装、文件下载
│   │   └── views/
│   │       ├── dashboard/       # 数据看板（ECharts）
│   │       ├── employee/        # 员工管理
│   │       ├── department/      # 部门管理
│   │       └── expand/          # 待拓展占位页
│   ├── package.json
│   └── vite.config.js
└── tools/                       # 本地 Node.js + Maven
```

## 启动方式

### 1. 启动后端

```bash
cd backend
java -jar target/kikan-1.0.0.jar
```

- 后端地址：`http://localhost:8080`
- H2 控制台：`http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:mem:testdb`
  - User: `sa`

### 2. 启动前端

```bash
cd frontend
$env:Path = "D:\实习\Lab\Vue+Springboot\tools\node;" + $env:Path
npm run dev
```

- 打开 http://localhost:5173，自动跳转到登录页，输入 admin / 123456，即可进入系统。
- Vite 代理已将 `/employeeMasterList` 和 `/departmentMasterList` 转发到后端

## 功能截图说明

### 数据看板

- 顶部统计卡片：总员工数、部门数量、在职人数、本月新入职
- ECharts 图表：部门人数饼图、性别比例饼图、年度入职趋势折线图

### 员工管理

- 支持按编号、姓名、部门多条件组合查询
- 表格展示：编号、姓名、性别、年龄、部门、职位、手机号、邮箱、地址、入职日期、状态（标签颜色区分）
- 操作：登记、变更、删除、CSV 上传

### 部门管理

- 支持按编号、名称查询
- 表格展示：编号、名称、负责人、人数、描述、创建/更新日期
- 操作：登记、变更、删除、CSV 上传
