package com.ch.ebusiness.service;

import com.ch.ebusiness.entity.Order;
import java.util.List;

public interface OrderService {
    int insert(Order order);
    List<Order> selectByUserId(Integer userId);
    Order selectById(Integer id);
    int updateStatus(Integer id, String status);
}