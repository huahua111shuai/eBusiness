package com.ch.ebusiness.service.impl;

import com.ch.ebusiness.entity.Cart;
import com.ch.ebusiness.entity.Goods;
import com.ch.ebusiness.repository.CartMapper;
import com.ch.ebusiness.service.CartService;
import com.ch.ebusiness.service.GoodsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    @Resource
    private CartMapper cartMapper;

    @Resource
    private GoodsService goodsService;

    @Override
    public List<Cart> selectByUserId(Integer userId) {
        return cartMapper.selectByUserId(userId);
    }

    @Override
    @Transactional
    public int insert(Cart cart) {
        return cartMapper.insert(cart);
    }

    @Override
    @Transactional
    public int deleteById(Integer id) {
        return cartMapper.deleteById(id);
    }

    @Override
    @Transactional
    public int deleteByUserId(Integer userId) {
        return cartMapper.deleteByUserId(userId);
    }

    @Override
    @Transactional
    public int updateNum(Integer id, Integer num) {
        // 1. 查询购物车项
        Cart cart = cartMapper.selectById(id);
        if (cart == null) {
            return 0;
        }

        // 2. 查询商品库存
        Goods goods = goodsService.selectById(cart.getGoodsId());
        if (goods == null) {
            return 0;
        }

        // 3. 校验库存（修正quantity为num）
        if (num > goods.getStock()) {
            return 0;
        }

        // 4. 执行更新
        return cartMapper.updateNum(id, num);
    }
}