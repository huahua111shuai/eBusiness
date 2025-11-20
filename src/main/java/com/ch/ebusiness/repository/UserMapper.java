package com.ch.ebusiness.repository;

import com.ch.ebusiness.entity.User;

public interface UserMapper {
    User selectByEmail(String email);
    User selectById(Integer id);
    int insert(User user);
    int update(User user);
}