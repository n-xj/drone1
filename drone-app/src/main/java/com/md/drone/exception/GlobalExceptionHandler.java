package com.md.drone.exception;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * 将常见业务/状态异常转译为可读的页面或 HTTP 状态。
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 资源不存在、参数不合法时返回 400 并展示消息。
     *
     * @param ex 异常
     * @param m  模型
     * @return 视图名
     */
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleBadRequest(IllegalArgumentException ex, Model m) {
        m.addAttribute("message", ex.getMessage());
        return "error/400";
    }

    /**
     * AI/外部依赖异常时返回 503 与提示。
     *
     * @param ex 异常
     * @param m  模型
     * @return 视图名
     */
    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public String handleIllegalState(IllegalStateException ex, Model m) {
        m.addAttribute("message", ex.getMessage());
        return "error/503";
    }
}
