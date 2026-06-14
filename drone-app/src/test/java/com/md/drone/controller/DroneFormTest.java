package com.md.drone.controller;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * 表单与校验注解字段的存取在绑定逻辑外也可覆盖。
 */
class DroneFormTest {

    @Test
    void should_round_trip_all_fields() {
        DroneForm f = new DroneForm();
        f.setName("a");
        f.setModel("b");
        f.setSerialNo("c");
        f.setRemark("d");
        f.setRegenerateAttributes(Boolean.TRUE);
        assertEquals("a", f.getName());
        assertEquals("b", f.getModel());
        assertEquals("c", f.getSerialNo());
        assertEquals("d", f.getRemark());
        assertEquals(Boolean.TRUE, f.getRegenerateAttributes());
    }
}
