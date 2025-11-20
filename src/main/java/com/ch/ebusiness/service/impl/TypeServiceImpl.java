package com.ch.ebusiness.service.impl;

import com.ch.ebusiness.entity.Type;
import com.ch.ebusiness.repository.TypeMapper;
import com.ch.ebusiness.service.TypeService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.List;

@Service
public class TypeServiceImpl implements TypeService {

    @Resource
    private TypeMapper typeMapper;

    @Override
    public List<Type> selectAll() {
        return typeMapper.selectAll();
    }

    @Override
    public Type selectById(Integer id) {
        return typeMapper.selectById(id);
    }

    @Override
    @Transactional
    public int insert(Type type) {
        return typeMapper.insert(type);
    }

    @Override
    @Transactional
    public int update(Type type) {
        return typeMapper.update(type);
    }

    @Override
    @Transactional
    public int deleteById(Integer id) {
        return typeMapper.deleteById(id);
    }
}