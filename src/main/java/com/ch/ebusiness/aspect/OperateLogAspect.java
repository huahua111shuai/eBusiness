package com.ch.ebusiness.aspect;

import com.ch.ebusiness.entity.Admin;
import com.ch.ebusiness.entity.OperateLog;
import com.ch.ebusiness.repository.OperateLogMapper;
import com.ch.ebusiness.service.AdminService;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.Date;

@Aspect
@Component
public class OperateLogAspect {

    @Resource
    private OperateLogMapper operateLogMapper;
    @Resource
    private AdminService adminService;

    // 切入点：后台所有增删改方法（controller层）
    @Pointcut("execution(* com.ch.ebusiness.controller.admin.*Controller.*(..)) && " +
            "(execution(* insert*(..)) || execution(* update*(..)) || execution(* delete*(..)))")
    public void operatePointcut() {}

    @AfterReturning("operatePointcut()")
    public void recordLog(JoinPoint joinPoint) {
        // 1. 获取当前登录管理员信息
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        Admin admin = adminService.selectByUsername(username);

        // 2. 构建日志信息
        OperateLog log = new OperateLog();
        log.setAdminId(admin.getId());
        // 获取操作类型（insert/update/delete）
        String methodName = joinPoint.getSignature().getName();
        if (methodName.startsWith("insert")) {
            log.setOperation("新增");
        } else if (methodName.startsWith("update")) {
            log.setOperation("修改");
        } else if (methodName.startsWith("delete")) {
            log.setOperation("删除");
        }
        // 构建操作详情（简化版，可根据参数优化）
        String detail = "执行" + log.getOperation() + "操作，方法：" + methodName;
        log.setDetail(detail);
        log.setCreateTime(new Date());

        // 3. 插入日志
        operateLogMapper.insert(log);
    }
}