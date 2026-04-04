package com.stu.helloserver.entity;

import com.baomidou.mybatisplus.annotation.IdType; // [cite: 8]
import com.baomidou.mybatisplus.annotation.TableId; // [cite: 9]
import com.baomidou.mybatisplus.annotation.TableName; // [cite: 10]

@TableName("sys_user") // 绑定数据库表名 [cite: 11]
public class User {
    @TableId(type = IdType.AUTO) // 主键自增 [cite: 13, 14]
    private Long id; // [cite: 15]
    private String username; // [cite: 16]
    private String password; // [cite: 17]

    // Getter 和 Setter 方法 [cite: 18]
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}