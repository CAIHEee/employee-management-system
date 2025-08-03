# 📋 部门管理接口文档

## 基本信息
- **基础路径**: `/depts`
- **控制器**: `DeptController`
- **描述**: 部门信息管理系统RESTful API

## 接口列表

### 1. 分页查询部门列表
- **URL**: `/depts/list`
- **方法**: `GET`
- **描述**: 分页获取所有部门信息
- **请求参数**:
  - `page` (Integer, 可选): 页码，默认1
  - `pageSize` (Integer, 可选): 每页记录数，默认10
- **响应示例**:
  ```json
  {
    "code": 200,
    "msg": "操作成功",
    "data": {
      "total": 100,
      "list": [
        {
          "id": 1,
          "deptName": "学工部",
          "createTime": "2024-01-01 10:00:00",
          "updateTime": "2024-01-01 10:00:00",
          "isDeleted": 1
        }
      ]
    }
  }
  ```

### 2. 根据ID查询部门
- **URL**: `/depts/{id}`
- **方法**: `GET`
- **描述**: 根据部门ID获取单个部门详细信息
- **路径参数**:
  - `id` (Integer, 必填): 部门ID
- **响应示例**:
  ```json
  {
    "code": 200,
    "msg": "操作成功",
    "data": {
      "id": 1,
      "deptName": "学工部",
      "createTime": "2024-01-01 10:00:00",
      "updateTime": "2024-01-01 10:00:00",
      "isDeleted": 1
    }
  }
  ```
- **错误响应**:
  ```json
  {
    "code": 500,
    "msg": "部门不存在",
    "data": null
  }
  ```

### 3. 新增部门
- **URL**: `/depts`
- **方法**: `POST`
- **描述**: 创建新的部门
- **请求头**: `Content-Type: application/json`
- **请求体**:
  ```json
  {
    "deptName": "新部门名称"
  }
  ```
- **响应示例**:
  ```json
  {
    "code": 200,
    "msg": "操作成功",
    "data": null
  }
  ```
- **错误响应**:
  ```json
  {
    "code": 500,
    "msg": "添加部门失败",
    "data": null
  }
  ```

### 4. 更新部门
- **URL**: `/depts`
- **方法**: `PUT`
- **描述**: 更新现有部门信息
- **请求头**: `Content-Type: application/json`
- **请求体**:
  ```json
  {
    "id": 1,
    "deptName": "更新后的部门名称"
  }
  ```
- **响应示例**:
  ```json
  {
    "code": 200,
    "msg": "操作成功",
    "data": null
  }
  ```
- **错误响应**:
  ```json
  {
    "code": 500,
    "msg": "部门ID不能为空",
    "data": null
  }
  ```
  ```json
  {
    "code": 500,
    "msg": "更新部门失败",
    "data": null
  }
  ```

### 5. 删除部门
- **URL**: `/depts/{id}`
- **方法**: `DELETE`
- **描述**: 删除指定部门（逻辑删除）
- **路径参数**:
  - `id` (Integer, 必填): 部门ID
- **响应示例**:
  ```json
  {
    "code": 200,
    "msg": "操作成功",
    "data": null
  }
  ```
- **错误响应**:
  ```json
  {
    "code": 500,
    "msg": "删除部门失败",
    "data": null
  }
  ```

## 数据模型

### 部门实体(Dept)
| 字段名 | 类型 | 描述 | 示例 |
|--------|------|------|------|
| id | Integer | 部门ID | 1 |
| deptName | String | 部门名称 | "学工部" |
| createTime | LocalDateTime | 创建时间 | "2024-01-01 10:00:00" |
| updateTime | LocalDateTime | 更新时间 | "2024-01-01 10:00:00" |
| isDeleted | Integer | 删除状态(1:正常, 0:已删除) | 1 |

## 通用响应格式
所有接口返回统一格式的JSON响应：
```json
{
  "code": 200,        // 状态码：200成功，500失败
  "msg": "操作成功",   // 响应消息
  "data": {...}       // 响应数据
}
```

## 测试示例

### 新增部门
```bash
curl -X POST http://localhost:8080/depts \
  -H "Content-Type: application/json" \
  -d '{"deptName":"测试部门"}'
```

### 查询部门列表
```bash
curl -X GET "http://localhost:8080/depts/list?page=1&pageSize=10"
```

### 更新部门
```bash
curl -X PUT http://localhost:8080/depts \
  -H "Content-Type: application/json" \
  -d '{"id":1,"deptName":"更新后的部门名称"}'
```

### 删除部门
```bash
curl -X DELETE http://localhost:8080/depts/1
```