package com.ch.ebusiness.service.impl;

import com.ch.ebusiness.entity.OperateLog;
import com.ch.ebusiness.repository.OperateLogMapper;
import com.ch.ebusiness.service.OperateLogService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.List;

@Service
public class OperateLogServiceImpl implements OperateLogService {

    @Resource
    private OperateLogMapper operateLogMapper;

    @Override
    @Transactional
    public int insert(OperateLog operateLog) {
        return operateLogMapper.insert(operateLog);
    }

    @Override
    public List<OperateLog> selectAll() {
        return operateLogMapper.selectAll();
    }
}