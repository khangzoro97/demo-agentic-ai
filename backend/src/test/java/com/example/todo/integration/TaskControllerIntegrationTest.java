package com.example.todo.integration;

import com.example.todo.entity.Task;
import com.example.todo.entity.User;
import com.example.todo.repository.TaskRepository;
import com.example.todo.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration tests for TaskController
 * Tests real database interactions and security
 * Covers: TS-006, TS-007, TS-008, TS-009, TS-010
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class TaskControllerIntegrationTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private TaskRepository taskRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    private User testUser;
    private Task testTask;
    
    @BeforeEach
    void setUp() {
        // Create test user
        testUser = new User();
        testUser.setEmail("test@example.com");
        testUser.setPasswordHash(passwordEncoder.encode("password123"));
        testUser.setName("Test User");
        testUser = userRepository.save(testUser);
        
        // Create test task
        testTask = new Task();
        testTask.setTitle("Test Task");
        testTask.setDescription("Test Description");
        testTask.setCompleted(false);
        testTask.setUser(testUser);
        testTask = taskRepository.save(testTask);
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testCreateTask_Integration() throws Exception {
        // TS-006: Create a new task
        String taskJson = """
            {
                "title": "New Integration Task",
                "description": "Task created via integration test",
                "completed": false
            }
            """;
        
        mockMvc.perform(post("/api/tasks")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(taskJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.title").value("New Integration Task"))
                .andExpect(jsonPath("$.description").value("Task created via integration test"));
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testGetAllTasks_Integration() throws Exception {
        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.tasks").isArray())
                .andExpect(jsonPath("$.tasks[0].title").value("Test Task"));
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testUpdateTask_Integration() throws Exception {
        // TS-007: Update an existing task
        String updateJson = """
            {
                "title": "Updated Task Title",
                "description": "Updated Description"
            }
            """;
        
        mockMvc.perform(put("/api/tasks/" + testTask.getId())
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(updateJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Updated Task Title"))
                .andExpect(jsonPath("$.description").value("Updated Description"));
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testMarkTaskAsCompleted_Integration() throws Exception {
        // TS-009: Mark task as completed
        String updateJson = """
            {
                "completed": true
            }
            """;
        
        mockMvc.perform(put("/api/tasks/" + testTask.getId())
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(updateJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.completed").value(true));
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testDeleteTask_Integration() throws Exception {
        // TS-008: Delete a task
        mockMvc.perform(delete("/api/tasks/" + testTask.getId())
                .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Task deleted successfully"));
    }
    
    @Test
    void testAccessTasksWithoutAuthentication_Integration() throws Exception {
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
}

