package com.example.hello.service.impl;

import com.example.hello.dto.LoginRequest;
import com.example.hello.dto.LoginResponse;
import com.example.hello.entity.Emp;
import com.example.hello.mapper.EmpMapper;
import com.example.hello.service.LoginService;
import com.example.hello.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 登录服务实现类
 */
@Service
public class LoginServiceImpl implements LoginService {
    
    @Autowired
    private EmpMapper empMapper;
    
    @Autowired
    private JwtUtils jwtUtils;
    
    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        // 根据用户名查询员工
        Emp emp = empMapper.selectByUsername(loginRequest.getUsername());
        
        // 验证员工是否存在
        if (emp == null) {
            return null;
        }
        
        // 验证密码（这里简单比较明文密码，实际项目中应该加密存储和验证）
        if (!emp.getPassword().equals(loginRequest.getPassword())) {
            return null;
        }
        
        // 生成JWT令牌
        String token = jwtUtils.generateToken(emp.getId(), emp.getUsername());
        
        // 构建响应
        LoginResponse response = new LoginResponse();
        response.setId(emp.getId());
        response.setUsername(emp.getUsername());
        response.setName(emp.getRealname());
        response.setToken(token);
        
        return response;
    }
}