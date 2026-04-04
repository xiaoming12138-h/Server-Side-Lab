package com.stu.helloserver.service; // [cite: 53]

import com.stu.helloserver.common.Result; // [cite: 54]
import com.stu.helloserver.dto.UserDTO; // [cite: 55]

public interface UserService { // [cite: 56]
    Result<String> register(UserDTO userDTO); // [cite: 57]
    Result<String> login(UserDTO userDTO); // [cite: 58]
} // [cite: 59]