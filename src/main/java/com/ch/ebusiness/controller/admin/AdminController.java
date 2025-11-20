package com.ch.ebusiness.controller.admin;

import com.ch.ebusiness.entity.Admin;
import com.ch.ebusiness.service.AdminService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.annotation.Resource;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Resource
    private AdminService adminService;
    @Resource
    private PasswordEncoder passwordEncoder;

    @GetMapping("/toLogin")
    public String toLogin() {
        return "admin/login";
    }

    @GetMapping("/index")
    public String index() {
        return "admin/index";
    }

    @GetMapping("/adminInfo")
    public String adminInfo(Model model) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Admin admin = adminService.selectByUsername(username);
        model.addAttribute("admin", admin);
        return "admin/adminInfo";
    }

    @PostMapping("/updatePwd")
    public String updatePwd(String oldPwd, String newPwd, Model model) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Admin admin = adminService.selectByUsername(username);

        if (!passwordEncoder.matches(oldPwd, admin.getPassword())) {
            model.addAttribute("message", "原密码错误");
            return "admin/adminInfo";
        }

        admin.setPassword(passwordEncoder.encode(newPwd));
        adminService.update(admin);
        return "redirect:/logout";
    }

}