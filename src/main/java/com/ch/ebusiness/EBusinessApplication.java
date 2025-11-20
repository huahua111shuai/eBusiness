package com.ch.ebusiness;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// 扫描所有Mapper接口所在的包（替换为你的实际包路径）
@MapperScan("com.ch.ebusiness.repository")
@SpringBootApplication
public class EBusinessApplication {
    public static void main(String[] args) {
        SpringApplication.run(EBusinessApplication.class, args);
    }
}