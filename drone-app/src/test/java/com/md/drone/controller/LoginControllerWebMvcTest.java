package com.md.drone.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

/**
 * 登录页 GET 参数在仅切片 MVC 下即可验证。
 */
@WebMvcTest(LoginController.class)
class LoginControllerWebMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void should_show_message_when_error_param() throws Exception {
        mockMvc.perform(get("/login").param("error", "1"))
                .andExpect(status().isOk())
                .andExpect(view().name("login"))
                .andExpect(model().attribute("message", "用户名或密码错误"));
    }

    @Test
    void should_show_message_when_logout_param() throws Exception {
        mockMvc.perform(get("/login").param("logout", "1"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("message", "已安全退出"));
    }
}
