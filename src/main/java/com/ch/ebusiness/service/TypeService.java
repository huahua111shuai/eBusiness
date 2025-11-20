package com.ch.ebusiness.service;

import com.ch.ebusiness.entity.Type;
import java.util.List;

public interface TypeService {
    List<Type> selectAll();
    Type selectById(Integer id);
    int insert(Type type);
    int update(Type type);
    int deleteById(Integer id);
}