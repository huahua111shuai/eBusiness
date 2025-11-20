package com.ch.ebusiness.service.impl;

import com.ch.ebusiness.entity.Admin;
import com.ch.ebusiness.repository.AdminMapper;
import com.ch.ebusiness.service.AdminService;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;

@Service
public class AdminServiceImpl implements AdminService {

    @Resource
    private AdminMapper adminMapper;

    @Override
    public Admin selectByUsername(String username) {
        return adminMapper.selectByUsername(username);
    }

    @Override
    public int update(Admin admin) {
        return adminMapper.update(admin);
    }
}