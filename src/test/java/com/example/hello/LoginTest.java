package com.example.hello;

import com.example.hello.dto.LoginRequest;
import com.example.hello.dto.LoginResponse;
import com.example.hello.service.LoginService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 登录功能测试类
 */
@SpringBootTest
public class LoginTest {
    
    @Autowired
    private LoginService loginService;
    
    @Test
    public void testLoginSuccess() {
        LoginRequest request = new LoginRequest();
        request.setUsername("zhangsan");
        request.setPassword("123456");
        
        LoginResponse response = loginService.login(request);
        assertNotNull(response);
        assertNotNull(response.getToken());
        assertEquals("zhangsan", response.getUsername());
    }
    
    @Test
    public void testLoginFail() {
        LoginRequest request = new LoginRequest();
        request.setUsername("invalid");
        request.setPassword("invalid");
        
        LoginResponse response = loginService.login(request);
        assertNull(response);
    }
}