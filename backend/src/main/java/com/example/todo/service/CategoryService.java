package com.example.todo.service;

import com.example.todo.dto.CategoryRequest;
import com.example.todo.dto.CategoryResponse;
import com.example.todo.entity.Category;
import com.example.todo.entity.User;
import com.example.todo.repository.CategoryRepository;
import com.example.todo.repository.TaskRepository;
import com.example.todo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryService {
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private TaskRepository taskRepository;
    
    public CategoryResponse createCategory(String userEmail, CategoryRequest request) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        
        if (categoryRepository.existsByNameAndUserId(request.getName(), user.getId())) {
            throw new RuntimeException("Category name already exists");
        }
        
        Category category = new Category();
        category.setName(request.getName());
        category.setColor(request.getColor() != null ? request.getColor() : "#667eea");
        category.setDescription(request.getDescription());
        category.setUser(user);
        
        category = categoryRepository.save(category);
        return new CategoryResponse(category, 0L);
    }
    
    public List<CategoryResponse> getAllCategories(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        
        return categoryRepository.findByUserId(user.getId())
                .stream()
                .map(category -> {
                    Long taskCount = categoryRepository.countTasksByCategoryId(category.getId());
                    return new CategoryResponse(category, taskCount);
                })
                .collect(Collectors.toList());
    }
    
    public CategoryResponse updateCategory(String userEmail, Long categoryId, CategoryRequest request) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        
        Category category = categoryRepository.findByIdAndUserId(categoryId, user.getId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        
        if (request.getName() != null && !request.getName().equals(category.getName())) {
            if (categoryRepository.existsByNameAndUserIdAndIdNot(request.getName(), user.getId(), categoryId)) {
                throw new RuntimeException("Category name already exists");
            }
            category.setName(request.getName());
        }
        
        if (request.getColor() != null) {
            category.setColor(request.getColor());
        }
        
        if (request.getDescription() != null) {
            category.setDescription(request.getDescription());
        }
        
        category = categoryRepository.save(category);
        Long taskCount = categoryRepository.countTasksByCategoryId(category.getId());
        return new CategoryResponse(category, taskCount);
    }
    
    public void deleteCategory(String userEmail, Long categoryId) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        
        Category category = categoryRepository.findByIdAndUserId(categoryId, user.getId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        
        Long taskCount = categoryRepository.countTasksByCategoryId(categoryId);
        if (taskCount > 0) {
            throw new RuntimeException("Cannot delete category with assigned tasks");
        }
        
        categoryRepository.delete(category);
    }
}

