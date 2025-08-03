package com.example.hello.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 员工实体类
 */
public class Emp {
    /**
     * 员工编号，自增主键
     */
    private Integer id;
    
    /**
     * 用户名，2-20个字符
     */
    private String username;
    
    /**
     * 登录密码，存储加密后的密码字符串
     */
    private String password;
    
    /**
     * 真实姓名，2-10个字符
     */
    private String realname;
    
    /**
     * 性别，1男/2女
     */
    private Integer gender;
    
    /**
     * 手机号
     */
    private String phone;
    
    /**
     * 身份证号
     */
    private String idNumber;
    
    /**
     * 所属部门ID，关联dept表的id
     */
    private Integer deptId;
    
    /**
     * 职位
     */
    private String position;
    
    /**
     * 入职日期
     */
    private LocalDate entryDate;
    
    /**
     * 头像路径
     */
    private String avatar;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 修改时间
     */
    private LocalDateTime updateTime;
    
    /**
     * 删除状态，1可用/0删除
     */
    private Integer isDeleted;
    
    /**
     * 部门名称（关联查询字段）
     */
    private String deptName;
    
    /**
     * 工作经历列表
     */
    private List<EmpExpr> exprList;
    
    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getRealname() { return realname; }
    public void setRealname(String realname) { this.realname = realname; }
    
    public Integer getGender() { return gender; }
    public void setGender(Integer gender) { this.gender = gender; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getIdNumber() { return idNumber; }
    public void setIdNumber(String idNumber) { this.idNumber = idNumber; }
    
    public Integer getDeptId() { return deptId; }
    public void setDeptId(Integer deptId) { this.deptId = deptId; }
    
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    
    public LocalDate getEntryDate() { return entryDate; }
    public void setEntryDate(LocalDate entryDate) { this.entryDate = entryDate; }
    
    public String getAvatar() { return avatar; }
    public void setAvatar(String avatar) { this.avatar = avatar; }
    
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    
    public LocalDateTime getUpdateTime() { return updateTime; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }
    
    public Integer getIsDeleted() { return isDeleted; }
    public void setIsDeleted(Integer isDeleted) { this.isDeleted = isDeleted; }
    
    public String getDeptName() { return deptName; }
    public void setDeptName(String deptName) { this.deptName = deptName; }
    
    public List<EmpExpr> getExprList() { return exprList; }
    public void setExprList(List<EmpExpr> exprList) { this.exprList = exprList; }
}