#!/usr/bin/env python
# -*- coding: utf-8 -*-
"""
简易Git模拟器 - 用于演示基本的代码管理操作
"""

import os
import sys
import shutil
import datetime
import json
import hashlib

def log(message):
    """打印日志信息"""
    print(f"[GIT SIMULATOR] {message}")

def error(message):
    """打印错误信息"""
    print(f"[GIT SIMULATOR ERROR] {message}")

def check_git_repo():
    """检查当前目录是否是git仓库"""
    return os.path.exists('.git') and os.path.isdir('.git')

def create_gitignore():
    """创建.gitignore文件（如果不存在）"""
    if not os.path.exists('.gitignore'):
        gitignore_content = """
# 操作系统文件
.DS_Store
Thumbs.db

# IDE相关文件
.idea/
.classpath
.project
.settings/
*.iml
*.suo
*.ntvs*
*.njsproj
*.sln
*.sw?

# 构建输出目录
target/
bin/
out/
build/

# 依赖库目录
lib/

# 日志文件
logs/
*.log

# 测试相关
coverage/

# 环境变量文件
.env
.env.local
.env.production.local
.env.development.local

# 数据库文件
*.db
*.sql
*.sqlite

# Maven相关
*.jar
*.war
*.nar
*.ear
*.zip
*.tar.gz
*.rar

# 临时文件
*.tmp
*.temp
.cache/

# 系统配置文件
*.properties
*.conf
*.xml

# 编辑器临时文件
*~

# 编译生成的文件
*.class
*.o
*.obj
*.so
*.dll
*.exe
        """
        with open('.gitignore', 'w', encoding='utf-8') as f:
            f.write(gitignore_content.strip())
        log("已创建.gitignore文件")

def init():
    """初始化git仓库"""
    if check_git_repo():
        error("当前目录已经是git仓库")
        return 1
    
    # 创建.git目录结构
    os.makedirs('.git/refs/heads', exist_ok=True)
    os.makedirs('.git/refs/tags', exist_ok=True)
    os.makedirs('.git/objects', exist_ok=True)
    
    # 创建HEAD文件
    with open('.git/HEAD', 'w') as f:
        f.write('ref: refs/heads/master')
    
    # 创建config文件
    config_content = """
[core]
	repositoryformatversion = 0
	filemode = false
	bare = false
	logallrefupdates = true
	symlinks = false
	autocrlf = true
    """
    with open('.git/config', 'w') as f:
        f.write(config_content.strip())
    
    # 创建index文件
    with open('.git/index', 'w') as f:
        f.write('')
    
    create_gitignore()
    log("Git仓库初始化成功")
    return 0

def add(paths):
    """添加文件到暂存区"""
    if not check_git_repo():
        error("当前目录不是git仓库")
        return 1
    
    # 读取当前index
    index = {}
    if os.path.exists('.git/index'):
        try:
            with open('.git/index', 'r', encoding='utf-8') as f:
                content = f.read()
                if content:
                    index = json.loads(content)
        except:
            index = {}
    
    # 处理所有要添加的文件
    for path in paths:
        if os.path.isfile(path):
            # 计算文件哈希
            with open(path, 'rb') as f:
                file_hash = hashlib.sha1(f.read()).hexdigest()
            index[path] = file_hash
            log(f"已添加文件: {path}")
        elif os.path.isdir(path):
            # 递归添加目录下的文件
            for root, dirs, files in os.walk(path):
                # 跳过.git目录
                dirs[:] = [d for d in dirs if d != '.git']
                # 检查.gitignore
                gitignore = os.path.join(root, '.gitignore')
                ignore_patterns = []
                if os.path.exists(gitignore):
                    with open(gitignore, 'r', encoding='utf-8') as f:
                        for line in f:
                            line = line.strip()
                            if line and not line.startswith('#'):
                                ignore_patterns.append(line)
                
                for file in files:
                    file_path = os.path.join(root, file)
                    rel_path = os.path.relpath(file_path)
                    # 检查是否应该忽略
                    should_ignore = False
                    for pattern in ignore_patterns:
                        if pattern.endswith('/') and os.path.isdir(rel_path + '/'):
                            should_ignore = True
                            break
                        elif '*' in pattern:
                            import fnmatch
                            if fnmatch.fnmatch(rel_path, pattern):
                                should_ignore = True
                                break
                        elif rel_path == pattern or os.path.basename(rel_path) == pattern:
                            should_ignore = True
                            break
                    
                    if not should_ignore:
                        with open(file_path, 'rb') as f:
                            file_hash = hashlib.sha1(f.read()).hexdigest()
                        index[rel_path] = file_hash
                        log(f"已添加文件: {rel_path}")
    
    # 保存index
    with open('.git/index', 'w', encoding='utf-8') as f:
        json.dump(index, f, ensure_ascii=False, indent=2)
    
    log("添加操作完成")
    return 0

def commit(message):
    """提交暂存区到仓库"""
    if not check_git_repo():
        error("当前目录不是git仓库")
        return 1
    
    # 读取index
    if not os.path.exists('.git/index') or os.path.getsize('.git/index') == 0:
        error("没有要提交的内容，请先使用add命令")
        return 1
    
    with open('.git/index', 'r', encoding='utf-8') as f:
        content = f.read()
        if not content:
            error("没有要提交的内容，请先使用add命令")
            return 1
        index = json.loads(content)
    
    # 创建提交信息
    commit_info = {
        'message': message,
        'author': 'Trae AI <trae@example.com>',
        'date': datetime.datetime.now().isoformat(),
        'files': index
    }
    
    # 计算提交哈希
    commit_hash = hashlib.sha1(json.dumps(commit_info).encode()).hexdigest()
    
    # 保存提交信息
    os.makedirs(f'.git/objects/{commit_hash[:2]}', exist_ok=True)
    commit_file = f'.git/objects/{commit_hash[:2]}/{commit_hash[2:]}.json'
    with open(commit_file, 'w', encoding='utf-8') as f:
        json.dump(commit_info, f, ensure_ascii=False, indent=2)
    
    # 更新HEAD引用
    with open('.git/refs/heads/master', 'w') as f:
        f.write(commit_hash)
    
    log(f"提交成功: {commit_hash[:8]} - {message}")
    return 0

def push(remote=None):
    """模拟推送操作"""
    if not check_git_repo():
        error("当前目录不是git仓库")
        return 1
    
    if remote is None:
        remote = "origin"
    
    # 检查是否有master分支引用
    if not os.path.exists('.git/refs/heads/master'):
        error("没有可推送的提交，请先使用commit命令")
        return 1
    
    log(f"模拟推送到远程仓库: {remote}")
    log("注意：这只是一个模拟器，不会实际推送代码到远程服务器")
    return 0

def pull(remote=None):
    """模拟拉取操作"""
    if not check_git_repo():
        error("当前目录不是git仓库")
        return 1
    
    if remote is None:
        remote = "origin"
    
    log(f"模拟从远程仓库拉取: {remote}")
    log("注意：这只是一个模拟器，不会实际从远程服务器拉取代码")
    return 0

def clone(repo_url, target_dir=None):
    """模拟克隆操作"""
    log(f"模拟克隆仓库: {repo_url}")
    log("注意：这只是一个模拟器，不会实际克隆代码")
    
    if target_dir:
        if os.path.exists(target_dir):
            error(f"目标目录已存在: {target_dir}")
            return 1
        os.makedirs(target_dir)
        log(f"创建目标目录: {target_dir}")
    
    log("克隆操作模拟完成")
    return 0

def status():
    """查看工作区状态"""
    if not check_git_repo():
        error("当前目录不是git仓库")
        return 1
    
    log("Git仓库状态:")
    
    # 检查是否有.gitignore
    if not os.path.exists('.gitignore'):
        log("警告: 没有.gitignore文件，建议创建一个")
    
    # 检查index
    if not os.path.exists('.git/index') or os.path.getsize('.git/index') == 0:
        log("没有暂存的文件")
    else:
        with open('.git/index', 'r', encoding='utf-8') as f:
            content = f.read()
            if content:
                index = json.loads(content)
                log(f"暂存了 {len(index)} 个文件")
            else:
                log("没有暂存的文件")
    
    # 检查是否有提交
    if not os.path.exists('.git/refs/heads/master'):
        log("没有任何提交")
    else:
        with open('.git/refs/heads/master', 'r') as f:
            commit_hash = f.read().strip()
            log(f"当前HEAD: {commit_hash[:8]}")
    
    return 0

def main():
    """主函数"""
    if len(sys.argv) < 2:
        print("用法: python git_simulator.py <命令> [参数...]")
        print("支持的命令:")
        print("  init       - 初始化git仓库")
        print("  add        - 添加文件到暂存区")
        print("  commit     - 提交暂存区到仓库")
        print("  push       - 模拟推送到远程仓库")
        print("  pull       - 模拟从远程仓库拉取")
        print("  clone      - 模拟克隆仓库")
        print("  status     - 查看工作区状态")
        return 1
    
    command = sys.argv[1]
    args = sys.argv[2:]
    
    if command == 'init':
        return init()
    elif command == 'add':
        if not args:
            error("add命令需要指定文件或目录")
            return 1
        return add(args)
    elif command == 'commit':
        if not args:
            error("commit命令需要指定提交信息")
            return 1
        return commit(args[0])
    elif command == 'push':
        return push(args[0] if args else None)
    elif command == 'pull':
        return pull(args[0] if args else None)
    elif command == 'clone':
        if not args:
            error("clone命令需要指定仓库URL")
            return 1
        return clone(args[0], args[1] if len(args) > 1 else None)
    elif command == 'status':
        return status()
    else:
        error(f"未知命令: {command}")
        return 1

if __name__ == '__main__':
    sys.exit(main())