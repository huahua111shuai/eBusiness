package com.ch.ebusiness.controller;

import com.ch.ebusiness.entity.User;
import com.ch.ebusiness.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ModelAttribute;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class BeforeBaseController {
    @Resource
    protected UserService userService;

    @ModelAttribute
    public void isLogin(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated() ||
                "anonymousUser".equals(authentication.getPrincipal())) {
            response.sendRedirect(request.getContextPath() + "/toLogin");
        }
    }
}