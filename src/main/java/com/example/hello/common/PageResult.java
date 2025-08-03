package com.example.hello.common;

import java.util.List;

/**
 * 分页结果类
 */
public class PageResult<T> {
    /**
     * 总记录数
     */
    private Long total;
    
    /**
     * 当前页数据列表
     */
    private List<T> rows;
    
    /**
     * 无参构造函数
     */
    public PageResult() {
    }
    
    /**
     * 全参构造函数
     *
     * @param total 总记录数
     * @param rows  当前页数据列表
     */
    public PageResult(Long total, List<T> rows) {
        this.total = total;
        this.rows = rows;
    }
    
    public Long getTotal() {
        return total;
    }
    
    public void setTotal(Long total) {
        this.total = total;
    }
    
    public List<T> getRows() {
        return rows;
    }
    
    public void setRows(List<T> rows) {
        this.rows = rows;
    }
}