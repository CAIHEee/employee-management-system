# 🚀 GitHub 部署完整指南

## 📋 步骤1：创建GitHub仓库

### 1.1 登录GitHub创建新仓库
1. 访问 [github.com](https://github.com)
2. 点击右上角的 "+" → "New repository"
3. 填写仓库信息：
   - Repository name: `employee-management-system`
   - Description: `Spring Boot员工管理系统 - 完整的企业级解决方案`
   - 选择 **Public**
   - 不要勾选 "Initialize this repository with a README"（因为我们已有）
   - 点击 **Create repository**

## 📋 步骤2：推送代码到GitHub

### 2.1 在终端执行以下命令：

```bash
# 1. 移除旧的远程仓库（如果存在）
git remote remove origin

# 2. 添加新的远程仓库（替换YOUR_USERNAME为你的GitHub用户名）
git remote add origin https://github.com/YOUR_USERNAME/employee-management-system.git

# 3. 推送代码到GitHub
git push -u origin main
```

### 2.2 如果遇到权限问题：

```bash
# 使用SSH方式（推荐）
git remote set-url origin git@github.com:YOUR_USERNAME/employee-management-system.git

# 或者使用HTTPS with token
git remote set-url origin https://YOUR_TOKEN@github.com/YOUR_USERNAME/employee-management-system.git
```

## 📋 步骤3：验证部署

### 3.1 检查GitHub仓库
- 访问 `https://github.com/YOUR_USERNAME/employee-management-system`
- 确认所有文件已正确上传
- 检查项目结构是否完整

### 3.2 启用GitHub Actions（可选）
1. 进入仓库的 **Actions** 标签页
2. 启用GitHub Actions工作流
3. 配置必要的Secrets：
   - `DOCKERHUB_USERNAME` - DockerHub用户名
   - `DOCKERHUB_TOKEN` - DockerHub访问令牌

## 📋 步骤4：Docker Hub部署（可选）

### 4.1 创建Docker Hub仓库
1. 登录 [hub.docker.com](https://hub.docker.com)
2. 创建新的仓库：`employee-management-system`

### 4.2 本地构建和推送
```bash
# 构建镜像
docker build -t employee-management-system .

# 标记镜像
docker tag employee-management-system:latest yourusername/employee-management-system:latest

# 推送镜像
docker push yourusername/employee-management-system:latest
```

## 📋 步骤5：一键启动开发环境

### 5.1 使用Docker Compose启动完整环境：

```bash
# 克隆项目（如果在新环境）
git clone https://github.com/YOUR_USERNAME/employee-management-system.git
cd employee-management-system

# 启动所有服务（MySQL + MinIO + 应用）
docker-compose up -d

# 检查服务状态
docker-compose ps
```

### 5.2 访问应用：
- **应用**: http://localhost:8080
- **MinIO控制台**: http://localhost:9001 (minioadmin/minioadmin123)
- **MySQL**: localhost:3306

## 📋 步骤6：生产环境部署

### 6.1 云服务器部署

#### 使用Docker部署：
```bash
# 在服务器上执行
sudo docker run -d \
  --name employee-app \
  -p 80:8080 \
  -e SPRING_PROFILES_ACTIVE=prod \
  -e DB_HOST=your-db-host \
  -e DB_USERNAME=your-db-user \
  -e DB_PASSWORD=your-db-password \
  yourusername/employee-management-system:latest
```

#### 使用传统方式部署：
```bash
# 1. 构建JAR
mvn clean package

# 2. 上传到服务器
scp target/hello-0.0.1-SNAPSHOT.jar user@server:/opt/app/

# 3. 服务器上运行
java -jar hello-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

## 📋 步骤7：配置说明

### 7.1 环境变量配置

创建 `.env` 文件：
```bash
# 数据库配置
DB_HOST=localhost
DB_PORT=3306
DB_NAME=employee_db
DB_USERNAME=root
DB_PASSWORD=yourpassword

# MinIO配置
MINIO_ENDPOINT=http://localhost:9000
MINIO_ACCESS_KEY=minioadmin
MINIO_SECRET_KEY=minioadmin123
MINIO_BUCKET=employee-files

# JWT配置
JWT_SECRET=your-secret-key
JWT_EXPIRATION=86400000
```

### 7.2 配置文件优先级
1. `application.yml` - 默认配置
2. `application-prod.yml` - 生产环境
3. 环境变量 - 最高优先级

## 🔧 故障排除

### 常见问题：

1. **端口冲突**：
   ```bash
   # 检查端口占用
   netstat -tulnp | grep 8080
   
   # 修改docker-compose.yml中的端口映射
   ```

2. **数据库连接失败**：
   ```bash
   # 检查MySQL容器状态
   docker-compose logs mysql
   
   # 手动连接测试
   mysql -h localhost -u root -p employee_db
   ```

3. **文件上传失败**：
   ```bash
   # 检查MinIO状态
   docker-compose logs minio
   
   # 检查bucket是否存在
   mc ls local/employee-files
   ```

## 📞 支持

如果遇到问题：
1. 查看 [GitHub Issues](https://github.com/YOUR_USERNAME/employee-management-system/issues)
2. 创建新的Issue
3. 联系维护团队

---

## ✅ 部署检查清单

- [ ] 创建GitHub仓库
- [ ] 推送代码到GitHub
- [ ] 验证仓库内容
- [ ] 配置GitHub Actions（可选）
- [ ] 配置Docker Hub（可选）
- [ ] 测试本地Docker部署
- [ ] 测试生产环境部署
- [ ] 验证所有功能正常

现在您的项目已经完全准备好部署到GitHub了！按照以上步骤操作即可完成部署。