package com.ch.ebusiness.service;

import com.ch.ebusiness.entity.Cart;
import java.util.List;

public interface CartService {
    List<Cart> selectByUserId(Integer userId);
    int insert(Cart cart);
    int deleteById(Integer id);
    int deleteByUserId(Integer userId);
    int updateNum(Integer id, Integer num);

}