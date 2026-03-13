package com.example.springbootrestdemo.exception;

import com.example.springbootrestdemo.common.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 捕获所有 Exception 类型异常
    @ExceptionHandler(Exception.class)
    public Result<?> handleException(Exception e) {
        e.printStackTrace(); // 控制台打印异常堆栈（方便调试）
        return Result.error("服务器异常：" + e.getMessage());
    }

    // 捕获算术异常（如除零错误）
    @ExceptionHandler(ArithmeticException.class)
    public Result<?> handleArithmeticException(ArithmeticException e) {
        return Result.error(500, "算术运算错误：" + e.getMessage());
    }

    // 捕获空指针异常
    @ExceptionHandler(NullPointerException.class)
    public Result<?> handleNullPointerException(NullPointerException e) {
        return Result.error(500, "空指针异常：对象未初始化");
    }
}