package com.ch.ebusiness.controller;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TempController {

    @GetMapping("/fixadmin")
    public String fixAdmin() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String encoded = encoder.encode("123456");
        return "<h2>管理员密码 123456 的正确 BCrypt 加密结果（直接复制下面这串去数据库）：</h2>" +
                "<br><br>" +
                "<textarea style='width:800px;height:100px;font-size:18px;'>" + encoded + "</textarea>" +
                "<br><br>" +
                "<p style='color:red;font-size:20px;'>完整复制上面的字符串（包含所有 $ 和 .），粘贴覆盖 admin 表 password 字段</p>";
    }
}