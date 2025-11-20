package com.ch.ebusiness.service.impl;

import com.ch.ebusiness.entity.User;
import com.ch.ebusiness.repository.UserMapper;
import com.ch.ebusiness.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;

@Service
public class UserServiceImpl implements UserService {

    @Resource
    private UserMapper userMapper;

    // 根据邮箱查询用户（登录核心逻辑，必须正确实现）
    @Override
    public User selectByEmail(String email) {
        // 确保UserMapper.selectByEmail正确映射到数据库查询
        return userMapper.selectByEmail(email);
    }

    @Override
    @Transactional
    public int insert(User user) {
        return userMapper.insert(user);
    }

    @Override
    public User selectById(Integer id) {
        return userMapper.selectById(id);
    }
    @Override
    @Transactional
    public int update(User user) {
        return userMapper.update(user);
    }
}