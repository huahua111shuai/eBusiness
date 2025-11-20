package com.ch.ebusiness.controller.before;

import com.ch.ebusiness.entity.User;
import com.ch.ebusiness.service.UserService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.annotation.Resource;

@Controller
public class UserController {

    @Resource
    private UserService userService;
    @Resource
    private PasswordEncoder passwordEncoder;

    // 跳转到注册页
    @GetMapping("/toRegister")
    public String toRegister(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    // 处理注册请求（确保密码加密）
    @PostMapping("/register")
    public String register(User user, Model model) {
        // 检查邮箱是否已注册
        if (userService.selectByEmail(user.getEmail()) != null) {
            model.addAttribute("message", "邮箱已被注册");
            return "register";
        }
        // 密码加密（必须与Security使用的编码器一致）
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userService.insert(user);
        return "redirect:/toLogin"; // 注册成功跳转到登录页
    }

    // 跳转到登录页（与Security的loginPage配置一致）
    @GetMapping("/toLogin")
    public String toLogin() {
        return "login";
    }

    // 用户信息页（登录后可访问）
    @GetMapping("/user/info")
    public String userInfo(Model model) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.selectByEmail(email);
        model.addAttribute("user", user);
        return "user/info";
    }

    // 新增：跳转到修改密码页面
    @GetMapping("/user/updatePassword")
    public String toUpdatePassword(Model model) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.selectByEmail(email);
        model.addAttribute("userId", user.getId());
        return "user/updatePassword";
    }

    // 新增：处理修改密码请求
    @PostMapping("/user/updatePassword")
    public String updatePassword(@RequestParam Integer id,
                                 @RequestParam String oldPassword,
                                 @RequestParam String newPassword,
                                 @RequestParam String confirmPassword,
                                 Model model) {
        User user = userService.selectById(id); // 需要在UserService和UserMapper中添加selectById方法

        // 验证原密码
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            return "redirect:/user/updatePassword?error";
        }

        // 验证两次输入的新密码是否一致
        if (!newPassword.equals(confirmPassword)) {
            return "redirect:/user/updatePassword?mismatch";
        }

        // 密码加密并更新
        user.setPassword(passwordEncoder.encode(newPassword));
        userService.update(user);

        return "redirect:/user/updatePassword?success";
    }

    // 新增：处理更新用户信息请求
    @PostMapping("/user/updateInfo")
    public String updateInfo(User user, Model model) {
        // 获取当前登录用户信息
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User currentUser = userService.selectByEmail(email);

        // 确保用户只能修改自己的信息
        if (!currentUser.getId().equals(user.getId())) {
            model.addAttribute("message", "无权修改此用户信息");
            return "user/error";
        }

        // 保留原密码（避免表单中没有密码字段导致密码被清空）
        user.setPassword(currentUser.getPassword());
        userService.update(user);

        // 更新成功后重新查询用户信息并返回信息页
        model.addAttribute("user", userService.selectById(user.getId()));
        model.addAttribute("successMsg", "信息修改成功");
        return "user/info";
    }
}