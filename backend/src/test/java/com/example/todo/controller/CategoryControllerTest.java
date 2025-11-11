package com.example.todo.controller;

import com.example.todo.dto.CategoryRequest;
import com.example.todo.dto.CategoryResponse;
import com.example.todo.service.CategoryService;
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
import static org.mockito.Mockito.doThrow;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration tests for CategoryController
 * Covers test scenarios: TS-011, TS-012, TS-013, TS-014, TS-015, TS-020
 */
@WebMvcTest(CategoryController.class)
class CategoryControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private CategoryService categoryService;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testCreateCategory_Success() throws Exception {
        // TS-011: Create a new category
        CategoryRequest request = new CategoryRequest();
        request.setName("Work");
        request.setColor("#FF5733");
        request.setDescription("Work related tasks");
        
        CategoryResponse response = new CategoryResponse();
        response.setId(1L);
        response.setName("Work");
        response.setColor("#FF5733");
        response.setDescription("Work related tasks");
        response.setUserId(1L);
        response.setTaskCount(0L);
        
        when(categoryService.createCategory(anyString(), any(CategoryRequest.class))).thenReturn(response);
        
        mockMvc.perform(post("/api/categories")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Work"))
                .andExpect(jsonPath("$.color").value("#FF5733"))
                .andExpect(jsonPath("$.description").value("Work related tasks"));
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testCreateCategory_DuplicateName() throws Exception {
        // TS-012: Create category with duplicate name
        CategoryRequest request = new CategoryRequest();
        request.setName("Work");
        
        when(categoryService.createCategory(anyString(), any(CategoryRequest.class)))
                .thenThrow(new RuntimeException("Category name already exists"));
        
        mockMvc.perform(post("/api/categories")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Category name already exists"));
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testGetAllCategories_Success() throws Exception {
        // TS-019: View all categories with task count
        CategoryResponse category1 = new CategoryResponse();
        category1.setId(1L);
        category1.setName("Work");
        category1.setTaskCount(5L);
        category1.setUserId(1L);
        
        CategoryResponse category2 = new CategoryResponse();
        category2.setId(2L);
        category2.setName("Personal");
        category2.setTaskCount(3L);
        category2.setUserId(1L);
        
        List<CategoryResponse> categories = Arrays.asList(category1, category2);
        
        when(categoryService.getAllCategories(anyString())).thenReturn(categories);
        
        mockMvc.perform(get("/api/categories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.categories").isArray())
                .andExpect(jsonPath("$.categories.length()").value(2))
                .andExpect(jsonPath("$.categories[0].name").value("Work"))
                .andExpect(jsonPath("$.categories[0].taskCount").value(5))
                .andExpect(jsonPath("$.categories[1].taskCount").value(3));
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testUpdateCategory_Success() throws Exception {
        // TS-013: Update an existing category
        CategoryRequest request = new CategoryRequest();
        request.setName("Updated Work");
        request.setColor("#FF0000");
        
        CategoryResponse response = new CategoryResponse();
        response.setId(1L);
        response.setName("Updated Work");
        response.setColor("#FF0000");
        response.setUserId(1L);
        response.setTaskCount(2L);
        
        when(categoryService.updateCategory(anyString(), any(Long.class), any(CategoryRequest.class)))
                .thenReturn(response);
        
        mockMvc.perform(put("/api/categories/1")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Work"))
                .andExpect(jsonPath("$.color").value("#FF0000"));
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testDeleteCategory_WithoutTasks() throws Exception {
        // TS-014: Delete a category without tasks
        mockMvc.perform(delete("/api/categories/1")
                .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Category deleted successfully"));
    }
    
    @Test
    @WithMockUser(username = "test@example.com")
    void testDeleteCategory_WithTasks() throws Exception {
        // TS-015: Delete a category with tasks assigned
        doThrow(new RuntimeException("Cannot delete category with assigned tasks"))
                .when(categoryService).deleteCategory(anyString(), any(Long.class));
        
        mockMvc.perform(delete("/api/categories/1")
                .with(csrf()))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Cannot delete category with assigned tasks"));
    }
    
    @Test
    void testAccessCategoriesWithoutAuthentication() throws Exception {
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

