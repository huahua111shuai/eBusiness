package com.ch.ebusiness.repository;

import com.ch.ebusiness.entity.Admin;

public interface AdminMapper {
    Admin selectByUsername(String username);
    int update(Admin admin);
}