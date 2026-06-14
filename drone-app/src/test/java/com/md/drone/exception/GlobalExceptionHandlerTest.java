package com.md.drone.exception;

import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * 全局异常到视图名的映射行为。
 */
class GlobalExceptionHandlerTest {

    @Test
    void should_map_illegal_argument_to_400() {
        GlobalExceptionHandler h = new GlobalExceptionHandler();
        Model m = new ExtendedModelMap();
        String view = h.handleBadRequest(new IllegalArgumentException("bad"), m);
        assertEquals("error/400", view);
        assertEquals("bad", m.getAttribute("message"));
    }

    @Test
    void should_map_illegal_state_to_503() {
        GlobalExceptionHandler h = new GlobalExceptionHandler();
        Model m = new ExtendedModelMap();
        String view = h.handleIllegalState(new IllegalStateException("down"), m);
        assertEquals("error/503", view);
        assertEquals("down", m.getAttribute("message"));
    }
}
