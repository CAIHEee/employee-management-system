package com.example.hello.controller;

import com.example.hello.common.Result;
import com.example.hello.dto.LoginRequest;
import com.example.hello.dto.LoginResponse;
import com.example.hello.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
/**
 * 登录控制器
 */
@RestController
@CrossOrigin
@RequestMapping("/login")
public class LoginController {
    
    @Autowired
    private LoginService loginService;
    
    /**
     * 员工登录接口
     */
    @PostMapping
    public Result<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        LoginResponse loginResponse = loginService.login(loginRequest);
        
        if (loginResponse != null) {
            return Result.success(loginResponse);
        } else {
            return Result.error(401, "用户名或密码错误");
        }
    }
}