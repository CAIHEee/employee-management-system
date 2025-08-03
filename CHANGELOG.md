# Maven配置与修复记录


### 1. Maven依赖问题

#### 问题描述
- Maven下载速度慢

#### 解决方案
1. **版本冲突解决**：遵循Spring Boot DependencyManagement管理的4.9.3版本



### 1. Maven阿里云镜像配置

#### 问题描述
- Maven中央仓库访问慢
- 依赖下载经常超时

#### 解决方案
创建项目级settings.xml文件，配置阿里云镜像源

#### 配置文件
```xml:settings.xml
<?xml version="1.0" encoding="UTF-8"?>
<settings xmlns="http://maven.apache.org/SETTINGS/1.0.0"
          xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
          xsi:schemaLocation="http://maven.apache.org/SETTINGS/1.0.0 http://maven.apache.org/xsd/settings-1.0.0.xsd">
    
    <mirrors>
        <mirror>
            <id>aliyunmaven</id>
            <mirrorOf>*</mirrorOf>
            <name>Aliyun Maven</name>
            <url>https://maven.aliyun.com/repository/public</url>
        </mirror>
    </mirrors>
    
    <profiles>
        <profile>
            <id>aliyun-repositories</id>
            <activation>
                <activeByDefault>true</activeByDefault>
            </activation>
            <repositories>
                <repository>
                    <id>aliyun-central</id>
                    <name>aliyun maven</name>
                    <url>https://maven.aliyun.com/repository/central</url>
                </repository>
                <repository>
                    <id>aliyun-public</id>
                    <name>aliyun maven public</name>
                    <url>https://maven.aliyun.com/repository/public</url>
                </repository>
            </repositories>
            <pluginRepositories>
                <pluginRepository>
                    <id>aliyun-plugin</id>
                    <name>aliyun plugin</name>
                    <url>https://maven.aliyun.com/repository/public</url>
                </pluginRepository>
            </pluginRepositories>
        </profile>
    </profiles>
</settings>
```

## 使用指南

### 快速启动
```bash
# 使用阿里云镜像编译
mvn clean compile -s settings.xml

# 启动应用
mvn spring-boot:run -s settings.xml
```

### 永久配置阿里云镜像
```bash
# 将settings.xml复制到用户Maven配置目录
mkdir -p ~/.m2
cp settings.xml ~/.m2/settings.xml
```