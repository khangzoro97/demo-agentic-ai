package com.example.todo.integration;

import com.example.todo.entity.Category;
import com.example.todo.entity.Task;
import com.example.todo.entity.User;
import com.example.todo.repository.CategoryRepository;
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
 * Full integration tests for CategoryController with database
 * Covers: TS-011, TS-012, TS-013, TS-014, TS-015, TS-016, TS-017, TS-018, TS-019, TS-020
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class CategoryControllerIntegrationTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    @Autowired
    private TaskRepository taskRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    private User testUser;
    private Category testCategory;
    private Task testTask;
    
    @BeforeEach
    void setUp() {
        // Create test user
        testUser = new User();
        testUser.setEmail("test@example.com");
        testUser.setPasswordHash(passwordEncoder.encode("password123"));
        testUser.setName("Test User");
        testUser = userRepository.save(testUser);
        
        // Create test category
        testCategory = new Category();
        testCategory.setName("Work");
        testCategory.setColor("#FF5733");
        testCategory.setDescription("Work tasks");
        testCategory.setUser(testUser);
        testCategory = categoryRepository.save(testCategory);
        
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
    void testCreateCategory_Integration() throws Exception {
        // TS-011: Create a new category
        String categoryJson = """
            {
                "name": "Personal",
                "color": "#33FF57",
                "description": "Personal tasks"
            }
            """;
        
        mockMvc.perform(post("/api/categories")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(categoryJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Personal"))
                .andExpect(jsonPath("$.color").value("#33FF57"))
                .andExpect(jsonPath("$.description").value("Personal tasks"));
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testCreateCategory_DuplicateName_Integration() throws Exception {
        // TS-012: Create category with duplicate name
        String categoryJson = """
            {
                "name": "Work",
                "color": "#FF5733"
            }
            """;
        
        mockMvc.perform(post("/api/categories")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(categoryJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Category name already exists"));
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testUpdateCategory_Integration() throws Exception {
        // TS-013: Update an existing category
        String updateJson = """
            {
                "name": "Updated Work",
                "color": "#FF0000",
                "description": "Updated description"
            }
            """;
        
        mockMvc.perform(put("/api/categories/" + testCategory.getId())
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(updateJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Work"))
                .andExpect(jsonPath("$.color").value("#FF0000"));
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testDeleteCategory_WithoutTasks_Integration() throws Exception {
        // TS-014: Delete a category without tasks
        // Create a category without tasks
        Category emptyCategory = new Category();
        emptyCategory.setName("Empty");
        emptyCategory.setColor("#000000");
        emptyCategory.setUser(testUser);
        emptyCategory = categoryRepository.save(emptyCategory);
        
        mockMvc.perform(delete("/api/categories/" + emptyCategory.getId())
                .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Category deleted successfully"));
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testDeleteCategory_WithTasks_Integration() throws Exception {
        // TS-015: Delete a category with tasks assigned
        // Assign task to category
        testTask.setCategory(testCategory);
        taskRepository.save(testTask);
        
        mockMvc.perform(delete("/api/categories/" + testCategory.getId())
                .with(csrf()))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Cannot delete category with assigned tasks"));
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testAssignCategoryToTask_Integration() throws Exception {
        // TS-016: Assign category to a task
        String taskJson = """
            {
                "title": "Test Task",
                "categoryId": %d
            }
            """.formatted(testCategory.getId());
        
        mockMvc.perform(put("/api/tasks/" + testTask.getId())
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(taskJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.categoryId").value(testCategory.getId()))
                .andExpect(jsonPath("$.category.name").value("Work"));
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testFilterTasksByCategory_Integration() throws Exception {
        // TS-017: Filter tasks by category
        // Assign category to task
        testTask.setCategory(testCategory);
        taskRepository.save(testTask);
        
        // Create another task without category
        Task task2 = new Task();
        task2.setTitle("Task 2");
        task2.setUser(testUser);
        taskRepository.save(task2);
        
        mockMvc.perform(get("/api/tasks")
                .param("categoryId", String.valueOf(testCategory.getId())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.tasks").isArray())
                .andExpect(jsonPath("$.tasks.length()").value(1))
                .andExpect(jsonPath("$.tasks[0].categoryId").value(testCategory.getId()));
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testRemoveCategoryFromTask_Integration() throws Exception {
        // TS-018: Remove category from a task
        // First assign category
        testTask.setCategory(testCategory);
        taskRepository.save(testTask);
        
        // Then remove it
        String taskJson = """
            {
                "title": "Test Task",
                "categoryId": null
            }
            """;
        
        mockMvc.perform(put("/api/tasks/" + testTask.getId())
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(taskJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.categoryId").isEmpty());
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testGetAllCategories_WithTaskCount_Integration() throws Exception {
        // TS-019: View all categories with task count
        // Assign task to category
        testTask.setCategory(testCategory);
        taskRepository.save(testTask);
        
        mockMvc.perform(get("/api/categories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.categories").isArray())
                .andExpect(jsonPath("$.categories[0].name").value("Work"))
                .andExpect(jsonPath("$.categories[0].taskCount").value(1));
    }
    
    @Test
    void testAccessCategoriesWithoutAuthentication_Integration() throws Exception {
        // TS-020: Access categories without authentication
        mockMvc.perform(get("/api/categories"))
                .andExpect(status().isUnauthorized());
        
        mockMvc.perform(post("/api/categories")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isUnauthorized());
        
        mockMvc.perform(put("/api/categories/1")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isUnauthorized());
        
        mockMvc.perform(delete("/api/categories/1")
                .with(csrf()))
                .andExpect(status().isUnauthorized());
    }
}

