# IT岗位求职记录系统

## 项目简介

IT岗位求职记录系统是一个用于训练学生掌握数据库增删改查操作的教学系统。该系统允许用户管理IT岗位信息，包括添加、查询、修改和删除岗位记录。

## 技术架构

- **前端**：HTML5 + CSS3 + JavaScript
- **后端**：Java + Servlet
- **数据库**：MySQL
- **开发工具**：推荐使用IntelliJ IDEA或Eclipse
- **服务器**：Tomcat 9.0+

## 系统功能

### 1. 岗位信息管理

- **添加功能**：通过表单录入界面，包含企业名称、岗位名称、薪资范围、具体要求等字段
- **查询功能**：展示岗位列表，支持按企业名称、岗位名称、工作地点、岗位类型等条件筛选查询
- **删除功能**：在岗位列表中实现单条记录删除操作
- **修改功能**：实现岗位信息的更新和编辑

### 2. 其他特性

- 数据验证：对用户输入的岗位信息进行合法性校验
- 错误处理：实现友好的错误提示机制
- 响应式设计：确保在不同设备上都有良好的显示效果
- 开发者信息展示：在系统页面中清晰体现开发者信息

## 快速开始

### 1. 环境准备

- JDK 1.8+
- MySQL 5.7+
- Tomcat 9.0+
- Maven 3.6+

### 2. 数据库配置

1. 启动MySQL服务
2. 执行初始化脚本：

```sql
-- 在MySQL命令行中执行以下命令
mysql -u root -p
-- 输入密码后，执行以下命令
CREATE DATABASE IF NOT EXISTS itjobdb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE itjobdb;
-- 然后复制并执行backend/src/main/resources/init.sql文件中的所有SQL语句
```

3. 修改数据库连接参数（如果需要）：
   在`JobDAOImpl.java`文件中修改以下参数：
   ```java
   private static final String URL = "jdbc:mysql://localhost:3306/itjobdb?useSSL=false&serverTimezone=UTC&characterEncoding=utf8";
   private static final String USERNAME = "root";
   private static final String PASSWORD = "123456";
   ```

### 3. 部署运行

#### 前端部署

1. 将`frontend`目录下的文件部署到Web服务器的静态资源目录
2. 或直接在浏览器中打开`index.html`文件（使用localStorage存储数据）

#### 后端部署

1. 将项目打包为WAR文件：
   ```bash
   cd backend
   mvn clean package
   ```
2. 将生成的WAR文件复制到Tomcat的`webapps`目录
3. 启动Tomcat服务器
4. 访问 `http://localhost:8080/itjobrecorder/`

### 4. 使用说明

1. 打开系统页面，顶部显示开发者信息（学号：20234068，姓名：张凯军）
2. 通过顶部标签切换"添加岗位"和"岗位列表"功能
3. 在"添加岗位"页面填写岗位信息并保存
4. 在"岗位列表"页面查看、搜索、编辑和删除岗位记录

## 项目结构

```
it/
├── frontend/                 # 前端代码
│   └── index.html            # 主页面
├── backend/                  # 后端代码
│   ├── src/main/java/com/itjobrecorder/
│   │   ├── controller/       # 控制器
│   │   │   └── JobController.java
│   │   ├── service/          # 业务逻辑层
│   │   │   ├── JobService.java
│   │   │   └── JobServiceImpl.java
│   │   ├── dao/              # 数据访问层
│   │   │   ├── JobDAO.java
│   │   │   └── JobDAOImpl.java
│   │   └── model/            # 数据模型
│   │       └── Job.java
│   ├── src/main/resources/   # 资源文件
│   │   └── init.sql          # 数据库初始化脚本
│   └── webapp/WEB-INF/       # Web配置
│       └── web.xml
└── README.md                 # 项目说明文档
```

## 注意事项

1. 确保MySQL服务已启动，且数据库连接参数正确
2. 前端页面默认使用localStorage存储数据，如需连接后端API，请修改JavaScript中的数据处理逻辑
3. 本系统为教学演示系统，在实际生产环境中请加强安全措施

## 开发者信息

- **学号**：20234068
- **姓名**：张凯军