# 员工登录接口使用指南

## 接口概述
实现了基于JWT的员工登录功能，支持用户名密码登录，登录成功后返回JWT令牌用于后续请求认证。

## 接口详情

### 1. 登录接口
- **URL**: `POST /login`
- **Content-Type**: `application/json`
- **请求参数**:
```json
{
    "username": "zhangsan",
    "password": "123456"
}
```

### 2. 响应示例

#### 登录成功
```json
{
    "code": 1,
    "msg": "success",
    "data": {
        "id": 1,
        "username": "zhangsan",
        "name": "张三",
        "token": "eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJ6aGFuZ3NhbiIsImV4cCI6MTcwMzU1NjQwMH0.xxx"
    }
}
```

#### 登录失败
```json
{
    "code": 0,
    "msg": "用户名或密码错误",
    "data": null
}
```

## 使用示例

### 1. 登录测试
```bash
curl -X POST http://localhost:8080/login \
  -H "Content-Type: application/json" \
  -d '{"username":"zhangsan","password":"123456"}'
```

### 2. 使用token访问受保护接口
```bash
curl -X GET http://localhost:8080/emps \
  -H "token: eyJhbGciOiJIUzI1NiJ9.xxx"
```

## 测试数据

项目初始化时已插入测试数据：
- 用户名: zhangsan, 密码: 123456
- 用户名: lisi, 密码: 123456
- 用户名: wangwu, 密码: 123456

## 注意事项

1. **token有效期**: JWT令牌默认有效期为24小时（86400000毫秒）
2. **token传递**: 在后续请求的header中添加 `token: <JWT令牌>`
3. **未登录访问**: 未携带有效token的请求将返回401状态码
4. **密码安全**: 当前为演示目的，密码为明文存储，生产环境应使用加密存储

## 配置说明

在 `application.yml` 中可配置JWT参数：
```yaml
jwt:
  secret: zhixueyunfan2024  # JWT密钥
  expiration: 86400000      # 令牌有效期（毫秒）
```