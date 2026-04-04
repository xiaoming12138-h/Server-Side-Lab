package com.stu.helloserver.config;

import com.stu.helloserver.interceptor.AuthInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration // 必须加此注解，让 Spring 识别为配置类
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new AuthInterceptor())
                .addPathPatterns("/**") // 拦截所有请求（可根据需求调整，比如 /api/**）
                .excludePathPatterns(
                        "/user/login",    // 放行登录接口
                        "/user/register", // 放行注册接口
                        "/error"          // 放行 Spring Boot 默认错误页
                );
    }
}