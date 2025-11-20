package com.ch.ebusiness.service.impl;

import com.ch.ebusiness.entity.Goods;
import com.ch.ebusiness.repository.GoodsMapper;
import com.ch.ebusiness.service.GoodsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.List;

@Service
public class GoodsServiceImpl implements GoodsService {

    @Resource
    private GoodsMapper goodsMapper;

    @Override
    public List<Goods> selectAll() {
        return goodsMapper.selectAll();
    }

    @Override
    public List<Goods> selectOnSale() {
        return goodsMapper.selectOnSale();
    }

    @Override
    public Goods selectById(Integer id) {
        return goodsMapper.selectById(id);
    }

    @Override
    @Transactional
    public int insert(Goods goods) {
        return goodsMapper.insert(goods);
    }

    @Override
    @Transactional
    public int update(Goods goods) {
        return goodsMapper.update(goods);
    }

    @Override
    @Transactional
    public int deleteById(Integer id) {
        return goodsMapper.deleteById(id);
    }

    @Override
    @Transactional
    public boolean reduceStock(Integer id, Integer num) {
        int rows = goodsMapper.reduceStock(id, num);
        return rows > 0;
    }

    @Override
    public List<Goods> search(String keyword) {
        return goodsMapper.search(keyword);
    }

    @Override
    public List<Goods> selectByTypeId(Integer typeId) {
        return goodsMapper.selectByTypeId(typeId);
    }
}