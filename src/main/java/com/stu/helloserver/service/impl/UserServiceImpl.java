package com.stu.helloserver.service.impl; // [cite: 62]

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.stu.helloserver.common.Result;
import com.stu.helloserver.common.ResultCode;
import com.stu.helloserver.dto.UserDTO;
import com.stu.helloserver.entity.User;
import com.stu.helloserver.mapper.UserMapper;
import com.stu.helloserver.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service; // [cite: 63]
import java.util.UUID; // [cite: 66]

@Service // 将业务类交给 Spring 容器管理 [cite: 67]
public class UserServiceImpl implements UserService { // [cite: 68]

    @Autowired
    private UserMapper userMapper;

    @Override
    public Result<String> register(UserDTO userDTO) { // [cite: 71]
        // 1. 校验用户是否已存在 [cite: 72]
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", userDTO.getUsername());
        if (userMapper.selectCount(queryWrapper) > 0) {
            return Result.error(ResultCode.USER_HAS_EXISTED); // [cite: 75]
        }

        // 2. 存入真实数据库
        User newUser = new User();
        newUser.setUsername(userDTO.getUsername());
        newUser.setPassword(userDTO.getPassword());
        userMapper.insert(newUser);

        return Result.success("注册成功"); // [cite: 78]
    }

    @Override
    public Result<String> login(UserDTO userDTO) { // [cite: 81]
        // 1. 校验用户是否存在 [cite: 82]
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", userDTO.getUsername());
        User dbUser = userMapper.selectOne(queryWrapper);

        if (dbUser == null) {
            return Result.error(ResultCode.USER_NOT_EXIST); // [cite: 85]
        }

        // 2. 校验密码是否正确 [cite: 86]
        if (!dbUser.getPassword().equals(userDTO.getPassword())) {
            return Result.error(ResultCode.PASSWORD_ERROR); // [cite: 88]
        }

        // 3. 生成模拟的 Token 并返回
        String token = "Bearer " + UUID.randomUUID().toString().replace("-", "");
        return Result.success(token);
    }
}