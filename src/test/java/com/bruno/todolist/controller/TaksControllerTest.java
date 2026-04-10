package com.bruno.todolist.controller;

import com.bruno.todolist.dto.TaskRequest;
import com.bruno.todolist.dto.TaskResponse;
import com.bruno.todolist.entity.Status;
import com.bruno.todolist.service.TaskService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TaksController.class)
class TaksControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TaskService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void saveTask() throws Exception {
        // Arrange
        TaskRequest request = new TaskRequest(null, "Tarefa Teste", "Descrição", Status.EM_ANDAMENTO);
        TaskResponse response = new TaskResponse(1L, "Tarefa Teste", "Descrição", Status.EM_ANDAMENTO, LocalDateTime.now(), null);

        when(service.save(any(TaskRequest.class))).thenReturn(response);

        // Act & Assert
        mockMvc.perform(MockMvcRequestBuilders.post("/task")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").value(response.id()))
                .andExpect(jsonPath("$.titulo").value(response.titulo()))
                .andExpect(jsonPath("$.descricao").value(response.descricao()))
                .andExpect(jsonPath("$.status").value("EM_ANDAMENTO"))
                .andExpect(jsonPath("$.dataCriacao").exists());
    }
}