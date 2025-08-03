package com.example.hello.service.impl;

import com.example.hello.common.PageResult;
import com.example.hello.entity.Dept;
import com.example.hello.mapper.DeptMapper;
import com.example.hello.service.DeptService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 部门服务实现类
 */
@Service
public class DeptServiceImpl implements DeptService {
    
    @Autowired
    private DeptMapper deptMapper;
    
    /**
     * 分页查询部门列表
     *
     * @param page     页码
     * @param pageSize 每页记录数
     * @return 分页结果
     */
    @Override
    public PageResult<Dept> list(Integer page, Integer pageSize) {
        // 设置分页参数
        PageHelper.startPage(page, pageSize);
        // 查询数据
        Page<Dept> pageData = (Page<Dept>) deptMapper.selectAll();
        // 封装结果
        return new PageResult<>(pageData.getTotal(), pageData.getResult());
    }
    
    /**
     * 根据ID查询部门
     *
     * @param id 部门ID
     * @return 部门信息
     */
    @Override
    public Dept getById(Integer id) {
        return deptMapper.selectById(id);
    }
    
    /**
     * 新增部门
     *
     * @param dept 部门信息
     * @return 是否成功
     */
    @Override
    public boolean add(Dept dept) {
        return deptMapper.insert(dept) > 0;
    }
    
    /**
     * 更新部门
     *
     * @param dept 部门信息
     * @return 是否成功
     */
    @Override
    public boolean update(Dept dept) {
        return deptMapper.update(dept) > 0;
    }
    
    /**
     * 删除部门
     *
     * @param id 部门ID
     * @return 是否成功
     */
    @Override
    public boolean delete(Integer id) {
        return deptMapper.deleteById(id) > 0;
    }
}