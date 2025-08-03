package com.example.hello.controller;

import com.example.hello.common.PageRequest;
import com.example.hello.common.PageResult;
import com.example.hello.common.Result;
import com.example.hello.entity.Emp;
import com.example.hello.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 员工管理控制器
 */
@CrossOrigin
@RestController
@RequestMapping("/emps")
public class EmpController {
    
    @Autowired
    private EmpService empService;
    
    /**
     * 员工列表查询
     */
    @GetMapping
    public Result<PageResult<Emp>> list(@RequestParam(required = false) String name,
                                      @RequestParam(required = false) Integer gender,
                                      @RequestParam(required = false) String begin,
                                      @RequestParam(required = false) String end,
                                      @RequestParam(defaultValue = "1") Integer page,
                                      @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<Emp> pageResult = empService.list(name, gender, begin, end, page, pageSize);
        return Result.success(pageResult);
    }
    
    /**
     * 根据ID查询员工
     */
    @GetMapping("/{id}")
    public Result<Emp> getById(@PathVariable Integer id) {
        Emp emp = empService.getById(id);
        if (emp != null) {
            return Result.success(emp);
        }
        return Result.error("员工不存在");
    }
    
    /**
     * 新增员工
     */
    @PostMapping
    public Result<Void> add(@RequestBody Emp emp) {
        if (empService.add(emp)) {
            return Result.success();
        }
        return Result.error("添加员工失败");
    }
    
    /**
     * 更新员工
     */
    @PutMapping
    public Result<Void> update(@RequestBody Emp emp) {
        if (emp.getId() == null) {
            return Result.error("员工ID不能为空");
        }
        if (empService.update(emp)) {
            return Result.success();
        }
        return Result.error("更新员工失败");
    }
    
    /**
     * 批量删除员工
     */
    @DeleteMapping
    public Result<Void> delete(@RequestParam("ids") List<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            return Result.error("请选择要删除的员工");
        }
        if (empService.delete(ids)) {
            return Result.success();
        }
        return Result.error("删除员工失败");
    }
    
    /**
     * 获取职位列表
     */
    @GetMapping("/positions")
    public Result<List<String>> getPositions() {
        List<String> positions = empService.getPositions();
        return Result.success(positions);
    }
}