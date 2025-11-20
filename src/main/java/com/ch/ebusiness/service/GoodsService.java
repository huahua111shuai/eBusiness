package com.ch.ebusiness.service;

import com.ch.ebusiness.entity.Goods;
import java.util.List;

public interface GoodsService {
    List<Goods> selectAll();
    List<Goods> selectOnSale();
    Goods selectById(Integer id);
    int insert(Goods goods);
    int update(Goods goods);
    int deleteById(Integer id);
    boolean reduceStock(Integer id, Integer num);
    List<Goods> search(String keyword);
    List<Goods> selectByTypeId(Integer typeId); // 新增方法
}