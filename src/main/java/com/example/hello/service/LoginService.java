package com.example.hello.service;

import com.example.hello.dto.LoginRequest;
import com.example.hello.dto.LoginResponse;

/**
 * 登录服务接口
 */
public interface LoginService {
    
    /**
     * 员工登录
     * @param loginRequest 登录请求
     * @return 登录响应，包含JWT令牌
     */
    LoginResponse login(LoginRequest loginRequest);
}