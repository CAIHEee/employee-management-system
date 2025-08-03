package com.example.hello.service.impl;

import com.example.hello.common.PageResult;
import com.example.hello.entity.Emp;
import com.example.hello.entity.EmpExpr;
import com.example.hello.enums.PositionEnum;
import com.example.hello.mapper.EmpMapper;
import com.example.hello.service.EmpService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 员工服务实现类
 */
@Service
public class EmpServiceImpl implements EmpService {
    
    @Autowired
    private EmpMapper empMapper;
    
    @Override
    public PageResult<Emp> list(String name, Integer gender, String begin, String end, Integer page, Integer pageSize) {
        PageHelper.startPage(page, pageSize);
        List<Emp> empList = empMapper.selectByCondition(name, gender, begin, end);
        
        // 设置职位名称
        empList.forEach(emp -> {
            if (emp.getPosition() != null) {
                try {
                    String positionName = PositionEnum.getNameByCode(Integer.parseInt(emp.getPosition()));
                    emp.setPosition(positionName != null ? positionName : emp.getPosition());
                } catch (NumberFormatException e) {
                    // 如果position不是数字，保持原值
                    emp.setPosition(emp.getPosition());
                }
            }
        });
        
        Page<Emp> pageData = (Page<Emp>) empList;
        return new PageResult<>(pageData.getTotal(), pageData.getResult());
    }
    
    @Override
    public Emp getById(Integer id) {
        Emp emp = empMapper.selectById(id);
        if (emp != null) {
            // 设置职位名称
            if (emp.getPosition() != null) {
                try {
                    String positionName = PositionEnum.getNameByCode(Integer.parseInt(emp.getPosition()));
                    emp.setPosition(positionName != null ? positionName : emp.getPosition());
                } catch (NumberFormatException e) {
                    // 如果position不是数字，保持原值
                    emp.setPosition(emp.getPosition());
                }
            }
            
            // 查询工作经历
            List<EmpExpr> exprList = empMapper.selectExprByEmpId(id);
            emp.setExprList(exprList);
        }
        return emp;
    }
    
    @Override
    @Transactional
    public boolean add(Emp emp) {
        // 新增员工
        int result = empMapper.insert(emp);
        if (result > 0 && emp.getExprList() != null && !emp.getExprList().isEmpty()) {
            // 设置员工ID到工作经历
            emp.getExprList().forEach(expr -> expr.setEmpId(emp.getId()));
            // 批量新增工作经历
            empMapper.batchInsertExpr(emp.getExprList());
        }
        return result > 0;
    }
    
    @Override
    @Transactional
    public boolean update(Emp emp) {
        // 更新员工信息
        int result = empMapper.update(emp);
        if (result > 0) {
            // 删除原有工作经历
            empMapper.deleteExprByEmpId(emp.getId());
            
            // 新增工作经历
            if (emp.getExprList() != null && !emp.getExprList().isEmpty()) {
                emp.getExprList().forEach(expr -> expr.setEmpId(emp.getId()));
                empMapper.batchInsertExpr(emp.getExprList());
            }
        }
        return result > 0;
    }
    
    @Override
    @Transactional
    public boolean delete(List<Integer> ids) {
        return empMapper.deleteByIds(ids) > 0;
    }
    
    @Override
    public List<String> getPositions() {
        return Arrays.stream(PositionEnum.values())
                .map(PositionEnum::getName)
                .collect(Collectors.toList());
    }
}