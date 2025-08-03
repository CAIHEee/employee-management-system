package com.example.hello.service;

import com.example.hello.common.PageResult;
import com.example.hello.entity.Dept;

/**
 * 部门服务接口
 */
public interface DeptService {
    
    /**
     * 分页查询部门列表
     *
     * @param page     页码
     * @param pageSize 每页记录数
     * @return 分页结果
     */
    PageResult<Dept> list(Integer page, Integer pageSize);
    
    /**
     * 根据ID查询部门
     *
     * @param id 部门ID
     * @return 部门信息
     */
    Dept getById(Integer id);
    
    /**
     * 新增部门
     *
     * @param dept 部门信息
     * @return 是否成功
     */
    boolean add(Dept dept);
    
    /**
     * 更新部门
     *
     * @param dept 部门信息
     * @return 是否成功
     */
    boolean update(Dept dept);
    
    /**
     * 删除部门
     *
     * @param id 部门ID
     * @return 是否成功
     */
    boolean delete(Integer id);
}