package com.example.hello.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hello.common.PageRequest;
import com.example.hello.common.PageResult;
import com.example.hello.common.Result;
import com.example.hello.entity.Dept;
import com.example.hello.service.DeptService;

/**
 * 部门管理控制器
 */
@RestController
@RequestMapping("/depts")
public class DeptController {
    
    @Autowired
    private DeptService deptService;
    
    /**
     * 分页查询部门列表
     *
     * @param pageRequest 分页参数
     * @return 分页结果
     */
    @GetMapping("/list")
    public Result<PageResult<Dept>> list(PageRequest pageRequest) {
        PageResult<Dept> pageResult = deptService.list(pageRequest.getPage(), pageRequest.getPageSize());
        return Result.success(pageResult);
    }
    
    /**
     * 根据ID查询部门
     *
     * @param id 部门ID
     * @return 部门信息
     */
    @GetMapping("/{id}")
    public Result<Dept> getById(@PathVariable Integer id) {
        Dept dept = deptService.getById(id);
        if (dept != null) {
            return Result.success(dept);
        }
        return Result.error("部门不存在");
    }
    
    /**
     * 新增部门
     *
     * @param dept 部门信息
     * @return 操作结果
     */
    @PostMapping
    public Result<Void> add(@RequestBody Dept dept) {
        if (deptService.add(dept)) {
            return Result.success();
        }
        return Result.error("添加部门失败");
    }
    
    /**
     * 更新部门
     *
     * @param dept 部门信息
     * @return 操作结果
     */
    @PutMapping
    public Result<Void> update(@RequestBody Dept dept) {
        if (dept.getId() == null) {
            return Result.error("部门ID不能为空");
        }
        if (deptService.update(dept)) {
            return Result.success();
        }
        return Result.error("更新部门失败");
    }
    
    /**
     * 删除部门
     *
     * @param id 部门ID
     * @return 操作结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        if (deptService.delete(id)) {
            return Result.success();
        }
        return Result.error("删除部门失败");
    }
}