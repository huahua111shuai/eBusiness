package com.ch.ebusiness.service;

import com.ch.ebusiness.entity.OperateLog;
import java.util.List;

public interface OperateLogService {
    int insert(OperateLog operateLog);
    List<OperateLog> selectAll();
}