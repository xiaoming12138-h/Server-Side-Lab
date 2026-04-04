package com.stu.helloserver.controller; // [cite: 93]

import com.stu.helloserver.common.Result; // [cite: 94]
import com.stu.helloserver.dto.UserDTO;
import com.stu.helloserver.service.UserService; // [cite: 96]
import org.springframework.beans.factory.annotation.Autowired; // [cite: 97]
import org.springframework.web.bind.annotation.*; // [cite: 97]

@RestController // [cite: 98]
@RequestMapping("/api/users") // [cite: 99]
public class UserController { // [cite: 100]

    @Autowired // [cite: 101]
    private UserService userService; // [cite: 102]

    // 1. 新增用户(注册) - 路径为 POST /api/users [cite: 103]
    @PostMapping // [cite: 104]
    public Result<String> register(@RequestBody UserDTO userDTO) { // [cite: 105]
        return userService.register(userDTO); // [cite: 106]
    } // [cite: 107]

    // 2. 用户登录路径为 POST /api/users/login [cite: 108]
    @PostMapping("/login") // [cite: 109]
    public Result<String> login(@RequestBody UserDTO userDTO) { // [cite: 110]
        return userService.login(userDTO); // [cite: 111]
    } // [cite: 112]

    // 3. 获取用户信息(查) - 用于测试拦截器放行 [cite: 113]
    @GetMapping("/{id}") // [cite: 114]
    public Result<String> getUser(@PathVariable("id") Long id) { // [cite: 115]
        return Result.success("查询成功，正在返回 ID为" + id + "的用户信息"); // [cite: 116]
    } // [cite: 117]
} // [cite: 118]