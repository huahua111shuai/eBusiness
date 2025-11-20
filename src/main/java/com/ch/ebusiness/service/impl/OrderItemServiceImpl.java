package com.ch.ebusiness.service.impl;

import com.ch.ebusiness.entity.OrderItem;
import com.ch.ebusiness.repository.OrderItemMapper;
import com.ch.ebusiness.service.OrderItemService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.List;

@Service
public class OrderItemServiceImpl implements OrderItemService {

    @Resource
    private OrderItemMapper orderItemMapper;

    @Override
    @Transactional
    public int batchInsert(List<OrderItem> orderItems) {
        return orderItemMapper.batchInsert(orderItems);
    }

    @Override
    public List<OrderItem> selectByOrderId(Integer orderId) {
        return orderItemMapper.selectByOrderId(orderId);
    }
}