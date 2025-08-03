# 员工管理功能开发完成

## 项目概述
基于SpringBoot + MyBatis + PageHelper完成了完整的员工管理功能接口开发，使用JDK1.8+新语法特性。

## 数据库表结构

### 1. 员工表 (emp)
| 字段名 | 类型 | 描述 |
|--------|------|------|
| id | INT | 员工编号，自增主键 |
| username | VARCHAR(20) | 用户名，2-20个字符 |
| password | VARCHAR(100) | 登录密码（加密存储） |
| realname | VARCHAR(10) | 真实姓名，2-10个字符 |
| gender | TINYINT(1) | 性别，1男/2女 |
| phone | CHAR(11) | 手机号 |
| id_number | CHAR(18) | 身份证号 |
| dept_id | INT | 所属部门ID |
| position | VARCHAR(20) | 职位 |
| entry_date | DATE | 入职日期 |
| avatar | VARCHAR(255) | 头像路径 |
| create_time | TIMESTAMP | 创建时间 |
| update_time | TIMESTAMP | 修改时间 |
| is_deleted | TINYINT(1) | 删除状态，1可用/0删除 |

### 2. 员工工作经历表 (emp_expr)
| 字段名 | 类型 | 描述 |
|--------|------|------|
| id | INT | 经历ID，自增主键 |
| emp_id | INT | 员工ID，外键 |
| company_name | VARCHAR(100) | 公司名称 |
| position | VARCHAR(50) | 职位 |
| start_date | DATE | 开始时间 |
| end_date | DATE | 结束时间（NULL表示至今） |
| description | TEXT | 工作描述 |
| create_time | TIMESTAMP | 创建时间 |
| update_time | TIMESTAMP | 修改时间 |

## 已实现接口

### 1. 员工列表查询
- **URL**: `GET /emps`
- **参数**:
  - `name` (可选): 员工姓名模糊查询
  - `gender` (可选): 性别筛选（1男/2女）
  - `begin` (可选): 入职日期开始时间
  - `end` (可选): 入职日期结束时间
  - `page` (默认1): 页码
  - `pageSize` (默认10): 每页记录数
- **示例**: `/emps?name=张&gender=1&page=1&pageSize=10`

### 2. 根据ID查询员工详情
- **URL**: `GET /emps/{id}`
- **示例**: `/emps/1`
- **返回**: 包含员工基本信息和工作经历列表

### 3. 新增员工
- **URL**: `POST /emps`
- **请求体**: 员工信息（包含工作经历列表）
- **示例**:
```json
{
  "username": "zhangsan",
  "password": "123456",
  "realname": "张三",
  "gender": 1,
  "phone": "13800138001",
  "idNumber": "110101199001011234",
  "deptId": 1,
  "position": "1",
  "entryDate": "2020-01-01",
  "avatar": "https://example.com/avatar.jpg",
  "exprList": [
    {
      "companyName": "百度科技有限公司",
      "position": "Java开发工程师",
      "startDate": "2015-07-01",
      "endDate": "2018-12-31",
      "description": "负责核心业务系统开发"
    }
  ]
}
```

### 4. 更新员工信息
- **URL**: `PUT /emps`
- **请求体**: 完整的员工信息（包含ID和工作经历）

### 5. 批量删除员工
- **URL**: `DELETE /emps?ids=1,2,3`
- **说明**: 逻辑删除，将is_deleted设置为0

### 6. 获取职位列表
- **URL**: `GET /emps/positions`
- **返回**: 职位名称列表

### 7. 文件上传
- **URL**: `POST /upload`
- **参数**: `file` (表单字段)
- **Content-Type**: `multipart/form-data`
- **示例**:
```bash
curl -X POST http://localhost:8080/upload \
  -F "file=@/path/to/image.jpg" \
  -H "Content-Type: multipart/form-data"
```
- **返回**:
```json
{
  "code": 1,
  "msg": "success",
  "data": "https://objectstorageapi.hzh.sealos.run/tfd8sv37-zxyf/8f7e4d2a9b3c4d5e6f7a8b9c0d1e2f3.jpg"
}
```

## 职位枚举值
- 1: 班主任
- 2: 讲师
- 3: 学工主管
- 4: 教研主管

## 技术特性

### JDK1.8+新语法使用
- Lambda表达式：在职位列表转换中使用
- Stream API：集合处理和转换
- Optional：避免空指针异常
- 方法引用：简化代码

### 功能特性
- **分页查询**: 使用PageHelper实现
- **逻辑删除**: 通过is_deleted字段实现
- **事务管理**: 使用@Transactional注解
- **关联查询**: 员工与部门、工作经历的关联
- **批量操作**: 批量删除和批量插入工作经历
- **动态SQL**: 使用MyBatis动态SQL实现条件查询
- **文件上传**: 集成MinIO对象存储服务，支持文件上传并返回访问URL

## 快速开始

### 1. 创建数据库表
```sql
-- 执行src/main/resources/sql/emp_schema.sql文件
```

### 2. 启动应用
```bash
# 开发环境
mvn spring-boot:run

# 或使用提供的脚本
./entrypoint.sh
```

### 3. 测试接口
```bash
# 查询员工列表
curl http://localhost:8080/emps?page=1&pageSize=10

# 查询员工详情
curl http://localhost:8080/emps/1

# 新增员工
curl -X POST http://localhost:8080/emps \
  -H "Content-Type: application/json" \
  -d '{"username":"test","password":"123456","realname":"测试","gender":1,"deptId":1,"position":"1","entryDate":"2023-01-01"}'

# 删除员工
curl -X DELETE "http://localhost:8080/emps?ids=1,2"

# 文件上传
curl -X POST http://localhost:8080/upload \
  -F "file=@/path/to/your/image.jpg" \
  -H "Content-Type: multipart/form-data"
```

## 注意事项
1. 所有删除操作为逻辑删除（is_deleted=0）
2. 新增和更新员工时会同步处理工作经历
3. 查询结果会自动关联部门名称和职位名称
4. 日期格式统一使用yyyy-MM-dd格式
5. 响应数据统一使用Result类包装