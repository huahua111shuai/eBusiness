package com.ch.ebusiness.service;

import com.ch.ebusiness.entity.OrderItem;
import java.util.List;

public interface OrderItemService {
    int batchInsert(List<OrderItem> orderItems);
    List<OrderItem> selectByOrderId(Integer orderId);
}