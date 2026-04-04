package com.stu.helloserver.interceptor;

import com.stu.helloserver.common.ResultCode;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;

public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws IOException {
        // 从请求头中获取 Authorization 令牌
        String token = request.getHeader("Authorization");

        // 令牌为空或不存在，直接拦截
        if (token == null || token.isEmpty()) {
            // 设置响应类型为 JSON
            response.setContentType("application/json;charset=UTF-8");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // 401 状态码

            // 构造和之前统一的错误 JSON 格式
            String errorJson = String.format(
                    "{\"code\": %d, \"msg\": \"%s\", \"data\": null}",
                    ResultCode.TOKEN_INVALID.getCode(),
                    ResultCode.TOKEN_INVALID.getMsg()
            );

            // 写入响应体
            response.getWriter().write(errorJson);
            return false; // 返回 false 表示拦截，不进入 Controller
        }

        // 令牌存在，放行
        return true;
    }
}