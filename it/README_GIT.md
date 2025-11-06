# 使用Trae进行代码管理

## 项目概述

本项目已配置了简易的Git模拟器，用于演示代码管理的基本操作，包括创建、拉取、推送、克隆等功能。由于系统中未安装Git命令行工具，我们使用Python脚本模拟了Git的核心功能。

## 支持的Git操作

### 1. 初始化Git仓库

```bash
python git_simulator.py init
```

此命令会在当前目录创建基本的Git仓库结构，包括：
- `.git` 目录及其子目录
- `.gitignore` 文件（适用于Java Web项目）
- 基本配置文件

### 2. 添加文件到暂存区

```bash
# 添加单个文件
python git_simulator.py add README.md

# 添加整个目录
python git_simulator.py add backend
python git_simulator.py add frontend

# 添加所有文件
python git_simulator.py add .
```

### 3. 提交更改

```bash
python git_simulator.py commit "提交信息"
```

示例：
```bash
python git_simulator.py commit "初始化项目代码"
```

### 4. 查看状态

```bash
python git_simulator.py status
```

此命令会显示当前仓库的状态，包括：
- 是否有.gitignore文件
- 暂存区的文件数量
- 当前HEAD指向的提交

### 5. 模拟推送（Push）

```bash
# 推送到默认远程仓库(origin)
python git_simulator.py push

# 推送到指定远程仓库
python git_simulator.py push my_remote
```

**注意**：这是模拟器，不会实际推送代码到远程服务器。

### 6. 模拟拉取（Pull）

```bash
# 从默认远程仓库拉取
python git_simulator.py pull

# 从指定远程仓库拉取
python git_simulator.py pull my_remote
```

**注意**：这是模拟器，不会实际从远程服务器拉取代码。

### 7. 模拟克隆（Clone）

```bash
# 克隆仓库到当前目录
python git_simulator.py clone https://example.com/repo.git

# 克隆仓库到指定目录
python git_simulator.py clone https://example.com/repo.git target_directory
```

**注意**：这是模拟器，不会实际克隆代码。

## 实际使用示例

### 完整的工作流程示例：

1. **初始化仓库**
```bash
python git_simulator.py init
```

2. **添加所有项目文件**
```bash
python git_simulator.py add .
```

3. **提交初始代码**
```bash
python git_simulator.py commit "初始化IT岗位求职记录系统"
```

4. **查看仓库状态**
```bash
python git_simulator.py status
```

5. **模拟推送到远程**
```bash
python git_simulator.py push origin
```

## 关于.gitignore文件

系统已自动创建了适合Java Web项目的.gitignore文件，忽略了以下类型的文件：

- IDE相关文件（.idea, .classpath, .project等）
- 构建输出目录（target, bin, out等）
- 依赖库（lib）
- 日志文件（logs）
- 环境变量文件（.env）
- 编译生成的文件（.class, .jar, .war等）
- 操作系统文件（.DS_Store, Thumbs.db等）

## 注意事项

1. 这是一个**模拟工具**，用于演示Git操作的基本概念
2. 不支持所有Git功能，仅实现了核心操作
3. 所有操作都在本地进行，不涉及实际的远程仓库
4. 提交历史以JSON格式保存在.git/objects目录中

## 项目信息

- **项目名称**：IT岗位求职记录系统
- **开发者**：张凯军（学号：20234068）
- **创建日期**：2025-10-23