package com.ch.ebusiness.repository;

import com.ch.ebusiness.entity.OrderItem;
import java.util.List;

public interface OrderItemMapper {
    int batchInsert(List<OrderItem> orderItems);
    List<OrderItem> selectByOrderId(Integer orderId);
}