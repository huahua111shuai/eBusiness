package com.ch.ebusiness.controller.admin;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ModelAttribute;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class AdminBaseController {

    @ModelAttribute
    public void isLogin(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // 获取当前登录信息
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated() ||
                "anonymousUser".equals(authentication.getPrincipal())) {
            // 未登录，跳转至登录页
            response.sendRedirect(request.getContextPath() + "/admin/toLogin");
        }
    }
}