#!/bin/bash

# Spring Boot Employee Management System - GitHub Deployment Script
# 一键部署到GitHub脚本

echo "🚀 开始部署到GitHub..."

# 检查git是否已安装
if ! command -v git &> /dev/null; then
    echo "❌ Git未安装，请先安装Git"
    exit 1
fi

# 检查是否已配置用户信息
if [[ -z "$(git config --global user.name)" ]] || [[ -z "$(git config --global user.email)" ]]; then
    echo "⚠️  请配置Git用户信息："
    echo "git config --global user.name \"Your Name\""
    echo "git config --global user.email \"your.email@example.com\""
    exit 1
fi

# 提示用户输入GitHub用户名
echo "请输入您的GitHub用户名："
read -r GITHUB_USERNAME

if [[ -z "$GITHUB_USERNAME" ]]; then
    echo "❌ GitHub用户名不能为空"
    exit 1
fi

# 设置仓库名称
REPO_NAME="employee-management-system"
REPO_URL="https://github.com/$GITHUB_USERNAME/$REPO_NAME.git"

echo "📝 正在配置GitHub仓库：$REPO_URL"

# 移除旧的远程仓库（如果存在）
git remote remove origin 2>/dev/null || true

# 添加新的远程仓库
git remote add origin "$REPO_URL"

# 推送代码到GitHub
echo "📤 正在推送代码到GitHub..."
git push -u origin main

if [ $? -eq 0 ]; then
    echo "✅ 部署成功！"
    echo "🔗 访问地址：https://github.com/$GITHUB_USERNAME/$REPO_NAME"
    echo ""
    echo "📖 下一步操作："
    echo "1. 访问上述链接查看项目"
    echo "2. 查看DEPLOYMENT_GUIDE.md获取详细部署说明"
    echo "3. 使用docker-compose.yml一键启动本地环境"
    echo ""
    echo "🐳 快速启动："
    echo "docker-compose up -d"
else
    echo "❌ 推送失败，请检查："
    echo "1. GitHub用户名是否正确"
    echo "2. 是否有GitHub访问权限"
    echo "3. 网络连接是否正常"
    echo ""
    echo "🛠️  手动操作："
    echo "1. 访问 https://github.com/new 创建仓库"
    echo "2. 仓库名：employee-management-system"
    echo "3. 执行：git remote set-url origin https://github.com/$GITHUB_USERNAME/employee-management-system.git"
    echo "4. 执行：git push -u origin main"
fi