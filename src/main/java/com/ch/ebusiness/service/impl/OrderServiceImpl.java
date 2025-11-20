package com.ch.ebusiness.service.impl;

import com.ch.ebusiness.entity.Order;
import com.ch.ebusiness.repository.OrderMapper;
import com.ch.ebusiness.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Resource
    private OrderMapper orderMapper;

    @Override
    @Transactional
    public int insert(Order order) {
        return orderMapper.insert(order);
    }

    @Override
    public List<Order> selectByUserId(Integer userId) {
        return orderMapper.selectByUserId(userId);
    }

    @Override
    public Order selectById(Integer id) {
        return orderMapper.selectById(id);
    }

    @Override
    @Transactional
    public int updateStatus(Integer id, String status) {
        return orderMapper.updateStatus(id, status);
    }
}