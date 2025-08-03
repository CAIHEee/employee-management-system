package com.example.hello.service;

import com.example.hello.common.PageResult;
import com.example.hello.entity.Emp;

import java.util.List;

/**
 * 员工服务接口
 */
public interface EmpService {
    
    /**
     * 分页查询员工列表
     */
    PageResult<Emp> list(String name, Integer gender, String begin, String end, Integer page, Integer pageSize);
    
    /**
     * 根据ID查询员工详情
     */
    Emp getById(Integer id);
    
    /**
     * 新增员工
     */
    boolean add(Emp emp);
    
    /**
     * 更新员工信息
     */
    boolean update(Emp emp);
    
    /**
     * 批量删除员工
     */
    boolean delete(List<Integer> ids);
    
    /**
     * 获取职位列表
     */
    List<String> getPositions();
}