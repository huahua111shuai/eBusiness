package com.ch.ebusiness.repository;

import com.ch.ebusiness.entity.Type;
import java.util.List;

public interface TypeMapper {
    List<Type> selectAll();
    Type selectById(Integer id);
    int insert(Type type);
    int update(Type type);
    int deleteById(Integer id);
}