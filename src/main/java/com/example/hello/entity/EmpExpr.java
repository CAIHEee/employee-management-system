package com.example.hello.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 员工工作经历实体类
 */
public class EmpExpr {
    /**
     * 经历ID，自增主键
     */
    private Integer id;
    
    /**
     * 员工ID，关联emp表的id
     */
    private Integer empId;
    
    /**
     * 公司名称
     */
    private String companyName;
    
    /**
     * 职位
     */
    private String position;
    
    /**
     * 开始时间
     */
    private LocalDate startDate;
    
    /**
     * 结束时间（NULL表示至今）
     */
    private LocalDate endDate;
    
    /**
     * 工作描述
     */
    private String description;
    
    /**
     * 记录创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 记录修改时间
     */
    private LocalDateTime updateTime;
    
    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public Integer getEmpId() { return empId; }
    public void setEmpId(Integer empId) { this.empId = empId; }
    
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    
    public LocalDateTime getUpdateTime() { return updateTime; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }
}