package com.md.drone.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 根路径到列表页的轻量重定向。
 */
@Controller
public class HomeController {

    /**
     * 访问应用根时进入无人机列表。
     *
     * @return 重定向目标
     */
    @GetMapping("/")
    public String home() {
        return "redirect:/drone";
    }
}
