package com.ch.ebusiness.repository;

import com.ch.ebusiness.entity.OperateLog;
import java.util.List;

public interface OperateLogMapper {
    int insert(OperateLog operateLog);
    List<OperateLog> selectAll();
}