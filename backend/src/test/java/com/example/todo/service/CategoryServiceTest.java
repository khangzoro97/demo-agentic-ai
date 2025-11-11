package com.example.todo.service;

import com.example.todo.dto.CategoryRequest;
import com.example.todo.dto.CategoryResponse;
import com.example.todo.entity.Category;
import com.example.todo.entity.User;
import com.example.todo.repository.CategoryRepository;
import com.example.todo.repository.TaskRepository;
import com.example.todo.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for CategoryService
 * Covers test scenarios: TS-011, TS-012, TS-013, TS-014, TS-015
 */
@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {
    
    @Mock
    private CategoryRepository categoryRepository;
    
    @Mock
    private UserRepository userRepository;
    
    @Mock
    private TaskRepository taskRepository;
    
    @InjectMocks
    private CategoryService categoryService;
    
    private User testUser;
    private Category testCategory;
    
    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setEmail("test@example.com");
        testUser.setName("Test User");
        
        testCategory = new Category();
        testCategory.setId(1L);
        testCategory.setName("Work");
        testCategory.setColor("#FF5733");
        testCategory.setDescription("Work related tasks");
        testCategory.setUser(testUser);
    }
    
    @Test
    void testCreateCategory_Success() {
        // TS-011: Create a new category
        CategoryRequest request = new CategoryRequest();
        request.setName("Personal");
        request.setColor("#33FF57");
        request.setDescription("Personal tasks");
        
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(testUser));
        when(categoryRepository.existsByNameAndUserId("Personal", 1L)).thenReturn(false);
        when(categoryRepository.save(any(Category.class))).thenAnswer(invocation -> {
            Category category = invocation.getArgument(0);
            category.setId(2L);
            return category;
        });
        when(categoryRepository.countTasksByCategoryId(2L)).thenReturn(0L);
        
        CategoryResponse response = categoryService.createCategory("test@example.com", request);
        
        assertNotNull(response);
        assertEquals("Personal", response.getName());
        assertEquals("#33FF57", response.getColor());
        assertEquals("Personal tasks", response.getDescription());
        verify(categoryRepository, times(1)).save(any(Category.class));
    }
    
    @Test
    void testCreateCategory_DuplicateName() {
        // TS-012: Create category with duplicate name
        CategoryRequest request = new CategoryRequest();
        request.setName("Work");
        
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(testUser));
        when(categoryRepository.existsByNameAndUserId("Work", 1L)).thenReturn(true);
        
        RuntimeException exception = assertThrows(RuntimeException.class, () -> 
            categoryService.createCategory("test@example.com", request));
        
        assertEquals("Category name already exists", exception.getMessage());
        verify(categoryRepository, never()).save(any(Category.class));
    }
    
    @Test
    void testGetAllCategories_Success() {
        // TS-019: View all categories with task count
        Category category1 = new Category();
        category1.setId(1L);
        category1.setName("Work");
        category1.setUser(testUser);
        
        Category category2 = new Category();
        category2.setId(2L);
        category2.setName("Personal");
        category2.setUser(testUser);
        
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(testUser));
        when(categoryRepository.findByUserId(1L)).thenReturn(Arrays.asList(category1, category2));
        when(categoryRepository.countTasksByCategoryId(1L)).thenReturn(5L);
        when(categoryRepository.countTasksByCategoryId(2L)).thenReturn(3L);
        
        List<CategoryResponse> categories = categoryService.getAllCategories("test@example.com");
        
        assertNotNull(categories);
        assertEquals(2, categories.size());
        assertEquals("Work", categories.get(0).getName());
        assertEquals(5L, categories.get(0).getTaskCount());
        assertEquals(3L, categories.get(1).getTaskCount());
    }
    
    @Test
    void testUpdateCategory_Success() {
        // TS-013: Update an existing category
        CategoryRequest request = new CategoryRequest();
        request.setName("Updated Work");
        request.setColor("#FF0000");
        request.setDescription("Updated description");
        
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(testUser));
        when(categoryRepository.findByIdAndUserId(1L, 1L)).thenReturn(Optional.of(testCategory));
        when(categoryRepository.existsByNameAndUserIdAndIdNot("Updated Work", 1L, 1L)).thenReturn(false);
        when(categoryRepository.save(any(Category.class))).thenReturn(testCategory);
        when(categoryRepository.countTasksByCategoryId(1L)).thenReturn(2L);
        
        CategoryResponse response = categoryService.updateCategory("test@example.com", 1L, request);
        
        assertNotNull(response);
        verify(categoryRepository, times(1)).save(any(Category.class));
    }
    
    @Test
    void testDeleteCategory_WithoutTasks() {
        // TS-014: Delete a category without tasks
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(testUser));
        when(categoryRepository.findByIdAndUserId(1L, 1L)).thenReturn(Optional.of(testCategory));
        when(categoryRepository.countTasksByCategoryId(1L)).thenReturn(0L);
        
        categoryService.deleteCategory("test@example.com", 1L);
        
        verify(categoryRepository, times(1)).delete(testCategory);
    }
    
    @Test
    void testDeleteCategory_WithTasks() {
        // TS-015: Delete a category with tasks assigned
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(testUser));
        when(categoryRepository.findByIdAndUserId(1L, 1L)).thenReturn(Optional.of(testCategory));
        when(categoryRepository.countTasksByCategoryId(1L)).thenReturn(3L);
        
        RuntimeException exception = assertThrows(RuntimeException.class, () -> 
            categoryService.deleteCategory("test@example.com", 1L));
        
        assertEquals("Cannot delete category with assigned tasks", exception.getMessage());
        verify(categoryRepository, never()).delete(any(Category.class));
    }
    
    @Test
    void testCreateCategory_UserNotFound() {
        CategoryRequest request = new CategoryRequest();
        request.setName("New Category");
        
        when(userRepository.findByEmail("nonexistent@example.com")).thenReturn(Optional.empty());
        
        assertThrows(UsernameNotFoundException.class, () -> 
            categoryService.createCategory("nonexistent@example.com", request));
    }
    
    @Test
    void testUpdateCategory_NotFound() {
        CategoryRequest request = new CategoryRequest();
        request.setName("Updated");
        
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(testUser));
        when(categoryRepository.findByIdAndUserId(999L, 1L)).thenReturn(Optional.empty());
        
        assertThrows(RuntimeException.class, () -> 
            categoryService.updateCategory("test@example.com", 999L, request));
    }
}

