package com.example.hello.common;

/**
 * 分页请求参数
 */
public class PageRequest {
    /**
     * 页码，默认为第1页
     */
    private Integer page = 1;
    
    /**
     * 每页记录数，默认为10条
     */
    private Integer pageSize = 10;
    
    public Integer getPage() {
        return page;
    }
    
    public void setPage(Integer page) {
        this.page = page;
    }
    
    public Integer getPageSize() {
        return pageSize;
    }
    
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
}