package com.md.drone.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;

/**
 * 登录提交走真实 Shiro IniRealm，覆盖 {@link org.apache.shiro.SecurityUtils#login} 路径。
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class LoginControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void should_redirect_to_drone_when_credentials_valid() throws Exception {
        mockMvc.perform(post("/login")
                .param("username", "admin")
                .param("password", "secret"))
                .andExpect(redirectedUrl("/drone"));
    }

    @Test
    void should_redirect_to_login_error_when_password_invalid() throws Exception {
        mockMvc.perform(post("/login")
                .param("username", "admin")
                .param("password", "wrong"))
                .andExpect(redirectedUrl("/login?error=1"));
    }
}
