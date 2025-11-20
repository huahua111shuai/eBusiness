package com.ch.ebusiness.service;

import com.ch.ebusiness.entity.Admin;

public interface AdminService {
    Admin selectByUsername(String username);
    int update(Admin admin);
}