package com.ch.ebusiness.repository;

import com.ch.ebusiness.entity.Order;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface OrderMapper {
    int insert(Order order);
    List<Order> selectByUserId(Integer userId);
    Order selectById(Integer id);
    int updateStatus(@Param("id") Integer id, @Param("status") String status);
}