package com.ch.ebusiness.service;

import com.ch.ebusiness.entity.User;

public interface UserService {
    User selectByEmail(String email);
    int insert(User user);
    int update(User user);
    User selectById(Integer id);
}