package com.ch.ebusiness.controller.admin;

import com.ch.ebusiness.entity.OperateLog;
import com.ch.ebusiness.service.OperateLogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.annotation.Resource;
import java.util.List;

@Controller
@RequestMapping("/admin/log")
public class OperateLogController extends com.ch.ebusiness.controller.admin.AdminBaseController {

    @Resource
    private OperateLogService operateLogService;

    @GetMapping("/selectAll")
    public String selectAll(Model model) {
        List<OperateLog> logList = operateLogService.selectAll();
        model.addAttribute("logList", logList);
        return "admin/selectLog";
    }
}