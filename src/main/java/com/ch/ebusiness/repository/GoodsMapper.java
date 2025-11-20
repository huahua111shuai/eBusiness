package com.ch.ebusiness.repository;

import com.ch.ebusiness.entity.Goods;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface GoodsMapper {
    List<Goods> selectAll();
    List<Goods> selectOnSale();
    Goods selectById(Integer id);
    int insert(Goods goods);
    int update(Goods goods);
    int deleteById(Integer id);
    int reduceStock(@Param("id") Integer id, @Param("num") Integer num);
    List<Goods> search(@Param("keyword") String keyword);
    List<Goods> selectByTypeId(Integer typeId); // 新增方法
}