package com.example.hello.interceptor;

import com.example.hello.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * JWT拦截器
 */
@Component
public class JwtInterceptor implements HandlerInterceptor {
    
    @Autowired
    private JwtUtils jwtUtils;
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 放行登录接口和文件上传接口
        String uri = request.getRequestURI();
        if (uri.equals("/login") || uri.startsWith("/upload")) {
            return true;
        }
        
        // 获取token
        String token = request.getHeader("token");
        
        // 验证token
        if (token == null || !jwtUtils.validateToken(token)) {
            response.setStatus(401);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write("{\"code\":0,\"msg\":\"未登录或token无效\",\"data\":null}");
            return false;
        }
        
        return true;
    }
}