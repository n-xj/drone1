package com.md.drone.controller;

import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.subject.Subject;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Shiro 表单登录/展示登录页（演示账号见 {@code shiro.ini}）。
 */
@Controller
public class LoginController {

    /**
     * 展示登录表单。
     *
     * @param error  是否展示错误
     * @param logout 是否因登出回到登录页
     * @param model  模型
     * @return 视图名
     */
    @GetMapping("/login")
    public String loginForm(@RequestParam(value = "error", required = false) String error,
            @RequestParam(value = "logout", required = false) String logout, Model model) {
        if (error != null) {
            model.addAttribute("message", "用户名或密码错误");
        }
        if (logout != null) {
            model.addAttribute("message", "已安全退出");
        }
        return "login";
    }

    /**
     * 执行 Shiro 认证并跳转至列表。
     *
     * @param username 用户名
     * @param password 密码
     * @return 重定向
     */
    @PostMapping("/login")
    public String loginSubmit(@RequestParam("username") String username,
            @RequestParam("password") String password) {
        Subject subject = SecurityUtils.getSubject();
        UsernamePasswordToken token = new UsernamePasswordToken(username, password);
        try {
            subject.login(token);
        }
        catch (AuthenticationException e) {
            return "redirect:/login?error=1";
        }
        return "redirect:/drone";
    }
}
