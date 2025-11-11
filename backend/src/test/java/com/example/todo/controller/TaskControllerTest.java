package com.example.todo.controller;

import com.example.todo.dto.TaskRequest;
import com.example.todo.dto.TaskResponse;
import com.example.todo.service.TaskService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration tests for TaskController
 * Covers test scenarios: TS-006, TS-007, TS-008, TS-009, TS-010
 */
@WebMvcTest(TaskController.class)
class TaskControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private TaskService taskService;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testCreateTask_Success() throws Exception {
        // TS-006: Create a new task
        TaskRequest request = new TaskRequest();
        request.setTitle("New Task");
        request.setDescription("Task Description");
        request.setCompleted(false);
        
        TaskResponse response = new TaskResponse();
        response.setId(1L);
        response.setTitle("New Task");
        response.setDescription("Task Description");
        response.setCompleted(false);
        response.setUserId(1L);
        
        when(taskService.createTask(anyString(), any(TaskRequest.class))).thenReturn(response);
        
        mockMvc.perform(post("/api/tasks")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.title").value("New Task"))
                .andExpect(jsonPath("$.description").value("Task Description"));
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testGetAllTasks_Success() throws Exception {
        TaskResponse task1 = new TaskResponse();
        task1.setId(1L);
        task1.setTitle("Task 1");
        task1.setUserId(1L);
        
        TaskResponse task2 = new TaskResponse();
        task2.setId(2L);
        task2.setTitle("Task 2");
        task2.setUserId(1L);
        
        List<TaskResponse> tasks = Arrays.asList(task1, task2);
        
        when(taskService.getAllTasks(anyString(), any())).thenReturn(tasks);
        
        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.tasks").isArray())
                .andExpect(jsonPath("$.tasks.length()").value(2))
                .andExpect(jsonPath("$.tasks[0].title").value("Task 1"));
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testUpdateTask_Success() throws Exception {
        // TS-007: Update an existing task
        TaskRequest request = new TaskRequest();
        request.setTitle("Updated Task");
        request.setDescription("Updated Description");
        request.setCompleted(true);
        
        TaskResponse response = new TaskResponse();
        response.setId(1L);
        response.setTitle("Updated Task");
        response.setDescription("Updated Description");
        response.setCompleted(true);
        response.setUserId(1L);
        
        when(taskService.updateTask(anyString(), any(Long.class), any(TaskRequest.class)))
                .thenReturn(response);
        
        mockMvc.perform(put("/api/tasks/1")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Updated Task"))
                .andExpect(jsonPath("$.completed").value(true));
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testUpdateTask_MarkAsCompleted() throws Exception {
        // TS-009: Mark task as completed
        TaskRequest request = new TaskRequest();
        request.setCompleted(true);
        
        TaskResponse response = new TaskResponse();
        response.setId(1L);
        response.setTitle("Test Task");
        response.setCompleted(true);
        response.setUserId(1L);
        
        when(taskService.updateTask(anyString(), any(Long.class), any(TaskRequest.class)))
                .thenReturn(response);
        
        mockMvc.perform(put("/api/tasks/1")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.completed").value(true));
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testDeleteTask_Success() throws Exception {
        // TS-008: Delete a task
        mockMvc.perform(delete("/api/tasks/1")
                .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Task deleted successfully"));
    }
    
    @Test
    void testAccessTasksWithoutAuthentication() throws Exception {
        // TS-010: Access tasks without authentication
        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isUnauthorized());
        
        mockMvc.perform(post("/api/tasks")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isUnauthorized());
        
        mockMvc.perform(put("/api/tasks/1")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isUnauthorized());
        
        mockMvc.perform(delete("/api/tasks/1")
                .with(csrf()))
                .andExpect(status().isUnauthorized());
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testUpdateTask_NotFound() throws Exception {
        TaskRequest request = new TaskRequest();
        request.setTitle("Updated Task");
        
        when(taskService.updateTask(anyString(), any(Long.class), any(TaskRequest.class)))
                .thenThrow(new RuntimeException("Task not found"));
        
        mockMvc.perform(put("/api/tasks/999")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Task not found"));
    }
}

