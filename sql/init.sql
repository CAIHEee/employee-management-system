-- 创建数据库表结构
CREATE DATABASE IF NOT EXISTS employee_db;
USE employee_db;

-- 部门表
CREATE TABLE IF NOT EXISTS dept (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL COMMENT '部门名称',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
);

-- 员工表
CREATE TABLE IF NOT EXISTS emp (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(255) NOT NULL COMMENT '密码',
    name VARCHAR(50) NOT NULL COMMENT '姓名',
    gender TINYINT DEFAULT 1 COMMENT '性别 1男 2女',
    image VARCHAR(300) COMMENT '头像',
    job TINYINT COMMENT '职位 1班主任 2讲师 3学工主管 4教研主管 5咨询师',
    entry_date DATE COMMENT '入职日期',
    dept_id INT COMMENT '部门ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (dept_id) REFERENCES dept(id) ON DELETE SET NULL
);

-- 员工工作经历表
CREATE TABLE IF NOT EXISTS emp_expr (
    id INT AUTO_INCREMENT PRIMARY KEY,
    emp_id INT NOT NULL COMMENT '员工ID',
    begin_date DATE COMMENT '开始日期',
    end_date DATE COMMENT '结束日期',
    company VARCHAR(100) COMMENT '公司名称',
    job VARCHAR(50) COMMENT '职位',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (emp_id) REFERENCES emp(id) ON DELETE CASCADE
);

-- 插入示例数据
INSERT INTO dept (name) VALUES 
('人事部'),
('技术部'),
('市场部'),
('财务部'),
('运营部');

INSERT INTO emp (username, password, name, gender, job, entry_date, dept_id) VALUES
('admin', '$2a$10$7JB720yubVSOfvK5j6s0oOjGHOOzn2oLs1yGCD6J7JxI1/MlUpOJe', '管理员', 1, 4, '2020-01-01', 2),
('zhangsan', '$2a$10$7JB720yubVSOfvK5j6s0oOjGHOOzn2oLs1yGCD6J7JxI1/MlUpOJe', '张三', 1, 2, '2021-03-15', 2),
('lisi', '$2a$10$7JB720yubVSOfvK5j6s0oOjGHOOzn2oLs1yGCD6J7JxI1/MlUpOJe', '李四', 2, 3, '2021-06-20', 1),
('wangwu', '$2a$10$7JB720yubVSOfvK5j6s0oOjGHOOzn2oLs1yGCD6J7JxI1/MlUpOJe', '王五', 1, 1, '2022-01-10', 3);

INSERT INTO emp_expr (emp_id, begin_date, end_date, company, job) VALUES
(2, '2018-07-01', '2020-12-31', 'ABC科技有限公司', 'Java开发工程师'),
(2, '2021-01-01', '2021-03-14', 'XYZ互联网公司', '高级开发工程师'),
(3, '2019-03-01', '2021-06-19', '人事咨询公司', 'HR专员');

-- 创建索引优化查询性能
CREATE INDEX idx_emp_dept_id ON emp(dept_id);
CREATE INDEX idx_emp_username ON emp(username);
CREATE INDEX idx_emp_expr_emp_id ON emp_expr(emp_id);