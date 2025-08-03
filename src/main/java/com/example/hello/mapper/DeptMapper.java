package com.example.hello.mapper;

import com.example.hello.entity.Dept;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 部门Mapper接口
 */
@Mapper
public interface DeptMapper {
    
    /**
     * 查询所有部门
     *
     * @return 部门列表
     */
    List<Dept> selectAll();
    
    /**
     * 根据ID查询部门
     *
     * @param id 部门ID
     * @return 部门信息
     */
    Dept selectById(@Param("id") Integer id);
    
    /**
     * 新增部门
     *
     * @param dept 部门信息
     * @return 影响行数
     */
    int insert(Dept dept);
    
    /**
     * 更新部门
     *
     * @param dept 部门信息
     * @return 影响行数
     */
    int update(Dept dept);
    
    /**
     * 删除部门（逻辑删除）
     *
     * @param id 部门ID
     * @return 影响行数
     */
    int deleteById(@Param("id") Integer id);
}