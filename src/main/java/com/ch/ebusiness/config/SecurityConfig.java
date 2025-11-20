package com.ch.ebusiness.config;

import com.ch.ebusiness.entity.Admin;
import com.ch.ebusiness.entity.User;
import com.ch.ebusiness.service.AdminService;
import com.ch.ebusiness.service.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // 全局只保留一个 BCrypt（给前台用户用），管理员我们后面单独指定明文
    @Bean

    public PasswordEncoder bcryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // ====================== 管理员专用 Provider：明文密码 ======================
    @Bean
    public AuthenticationProvider adminAuthenticationProvider(AdminService adminService) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        // 关键：管理员用明文匹配
        provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());  // 明文，不加密
        provider.setUserDetailsService(username -> {
            Admin admin = adminService.selectByUsername(username);
            if (admin == null) {
                throw new UsernameNotFoundException("管理员不存在: " + username);
            }
            return org.springframework.security.core.userdetails.User
                    .withUsername(admin.getUsername())
                    .password(admin.getPassword())   // 数据库里就是明文 123456
                    .roles("ADMIN")
                    .build();
        });
        return provider;
    }

    // ====================== 前台用户专用 Provider：保持 BCrypt 加密 ======================
    @Bean
    public AuthenticationProvider userAuthenticationProvider(UserService userService) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setPasswordEncoder(bcryptPasswordEncoder());  // 继续用 BCrypt
        provider.setUserDetailsService(email -> {
            User user = userService.selectByEmail(email);
            if (user == null) {
                throw new UsernameNotFoundException("用户不存在: " + email);
            }
            return org.springframework.security.core.userdetails.User
                    .withUsername(user.getEmail())
                    .password(user.getPassword())
                    .roles("USER")
                    .build();
        });
        return provider;
    }

    // ====================== 管理员过滤链（优先）======================
    @Bean
    @Order(1)
    public SecurityFilterChain adminSecurityFilterChain(HttpSecurity http,
                                                        AuthenticationProvider adminAuthenticationProvider) throws Exception {
        http
                .securityMatcher("/admin/**")
                .csrf(csrf -> csrf.disable())
                .authenticationProvider(adminAuthenticationProvider)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/admin/toLogin").permitAll()
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/admin/toLogin")
                        .loginProcessingUrl("/admin/login")
                        .usernameParameter("username")
                        .defaultSuccessUrl("/admin/index", true)
                        .failureUrl("/admin/toLogin?error")
                )
                .logout(logout -> logout
                        .logoutUrl("/admin/logout")
                        .logoutSuccessUrl("/admin/toLogin")
                        .invalidateHttpSession(true)
                );
        return http.build();
    }

    // ====================== 前台用户过滤链 ======================
    @Bean
    @Order(2)
    public SecurityFilterChain userSecurityFilterChain(HttpSecurity http,
                                                       AuthenticationProvider userAuthenticationProvider) throws Exception {
        http
                .securityMatcher("/**")
                .csrf(csrf -> csrf.disable())
                .authenticationProvider(userAuthenticationProvider)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/toLogin", "/toRegister", "/register",
                                "/goods/**", "/search", "/css/**", "/js/**", "/images/**").permitAll()
                        .requestMatchers("/user/**", "/cart/**", "/order/**").authenticated()
                        .anyRequest().permitAll()
                )
                .formLogin(form -> form
                        .loginPage("/toLogin")
                        .loginProcessingUrl("/login")
                        .usernameParameter("email")
                        .defaultSuccessUrl("/index", true)
                        .failureUrl("/toLogin?error")
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/toLogin")
                );
        return http.build();
    }
}