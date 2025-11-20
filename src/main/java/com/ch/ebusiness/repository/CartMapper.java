package com.ch.ebusiness.repository;

import com.ch.ebusiness.entity.Cart;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface CartMapper {
    List<Cart> selectByUserId(Integer userId);
    int insert(Cart cart);
    int deleteById(Integer id);
    int deleteByUserId(Integer userId);
    int updateNum(@Param("id") Integer id, @Param("num") Integer num);
    Cart selectById(Integer id);
}