package com.example.taskmanager;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    MockMvc mvc;

    @MockitoBean
    TaskService service;

    @Test
    void getAllReturnsOk() throws Exception {
        when(service.all()).thenReturn(
            List.of(new Task("Study", "TODO"))
        );

        mvc.perform(get("/api/tasks"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].title").value("Study"));
    }

    @Test
    void getByIdReturnsTask() throws Exception {
        Task task = new Task("Study", "TODO");
        task.setId(1L);
        when(service.get(1L)).thenReturn(task);

        mvc.perform(get("/api/tasks/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.title").value("Study"));
    }

    @Test
    void createReturnsCreated() throws Exception {
        Task task = new Task("Study", "TODO");
        when(service.create(any(Task.class))).thenReturn(task);

        mvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"Study\",\"status\":\"TODO\"}"))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.title").value("Study"));
    }

    @Test
    void deleteReturnsNoContent() throws Exception {
        doNothing().when(service).delete(1L);

        mvc.perform(delete("/api/tasks/1"))
            .andExpect(status().isNoContent());

        verify(service).delete(1L);
    }
}
