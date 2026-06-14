package com.md.drone.controller;

import com.md.drone.domain.Drone;
import com.md.drone.service.DroneService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

/**
 * 无人机列表、详情在 MockMvc 中返回预期间接视图。
 */
@WebMvcTest(controllers = DroneController.class)
class DroneControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DroneService droneService;

    @Test
    void should_return_list_view_when_get_drone() throws Exception {
        when(droneService.listByName(isNull())).thenReturn(Collections.emptyList());
        mockMvc.perform(get("/drone"))
                .andExpect(status().isOk())
                .andExpect(view().name("drone/list"));
    }

    @Test
    void should_return_detail_view_when_get_by_id() throws Exception {
        Drone d = new Drone();
        d.setId(1L);
        d.setName("n");
        when(droneService.getByIdOrThrow(1L)).thenReturn(d);
        mockMvc.perform(get("/drone/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("drone/detail"));
    }

    @Test
    void should_return_form_view_when_get_new() throws Exception {
        mockMvc.perform(get("/drone/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("drone/form"));
    }

    @Test
    void should_redirect_after_create_when_valid() throws Exception {
        Drone saved = new Drone();
        saved.setId(9L);
        when(droneService.create(any(DroneForm.class))).thenReturn(saved);
        mockMvc.perform(post("/drone")
                .param("name", "n")
                .param("model", "m")
                .param("serialNo", "s")
                .param("remark", "r"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/drone/9"));
    }

    @Test
    void should_return_form_when_create_validation_fails() throws Exception {
        mockMvc.perform(post("/drone")
                .param("name", "")
                .param("model", "m"))
                .andExpect(status().isOk())
                .andExpect(view().name("drone/form"));
    }

    @Test
    void should_return_form_when_edit() throws Exception {
        Drone d = new Drone();
        d.setId(1L);
        d.setName("a");
        d.setModel("b");
        d.setSerialNo("c");
        d.setRemark("d");
        when(droneService.getByIdOrThrow(1L)).thenReturn(d);
        mockMvc.perform(get("/drone/1/edit"))
                .andExpect(status().isOk())
                .andExpect(view().name("drone/form"));
    }

    @Test
    void should_redirect_after_update_when_valid() throws Exception {
        Drone out = new Drone();
        out.setId(1L);
        when(droneService.update(eq(1L), any(DroneForm.class))).thenReturn(out);
        mockMvc.perform(post("/drone/1")
                .param("name", "n")
                .param("model", "m")
                .param("regenerateAttributes", "false"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/drone/1"));
    }

    @Test
    void should_return_form_when_update_validation_fails() throws Exception {
        mockMvc.perform(post("/drone/1")
                .param("name", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("drone/form"));
    }

    @Test
    void should_redirect_to_list_on_delete() throws Exception {
        mockMvc.perform(post("/drone/2/delete"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/drone"));
        verify(droneService).delete(2L);
    }
}
