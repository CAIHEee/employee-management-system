package com.example.hello.mapper;

import com.example.hello.entity.Emp;
import com.example.hello.entity.EmpExpr;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 员工Mapper接口
 */
@Mapper
public interface EmpMapper {
    
    /**
     * 分页查询员工列表
     */
    List<Emp> selectByCondition(@Param("name") String name,
                               @Param("gender") Integer gender,
                               @Param("begin") String begin,
                               @Param("end") String end);
    
    /**
     * 根据ID查询员工详情
     */
    Emp selectById(@Param("id") Integer id);
    
    /**
     * 新增员工
     */
    int insert(Emp emp);
    
    /**
     * 更新员工信息
     */
    int update(Emp emp);
    
    /**
     * 批量删除员工（逻辑删除）
     */
    int deleteByIds(@Param("ids") List<Integer> ids);
    
    /**
     * 根据员工ID删除工作经历
     */
    int deleteExprByEmpId(@Param("empId") Integer empId);
    
    /**
     * 批量新增工作经历
     */
    int batchInsertExpr(@Param("exprList") List<EmpExpr> exprList);
    
    /**
     * 根据员工ID查询工作经历
     */
    List<EmpExpr> selectExprByEmpId(@Param("empId") Integer empId);
    
    /**
     * 根据用户名查询员工（用于登录）
     */
    Emp selectByUsername(@Param("username") String username);
}