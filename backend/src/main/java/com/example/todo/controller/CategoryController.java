package com.example.todo.controller;

import com.example.todo.dto.CategoryRequest;
import com.example.todo.dto.CategoryResponse;
import com.example.todo.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "http://localhost:3000")
public class CategoryController {
    
    @Autowired
    private CategoryService categoryService;
    
    @PostMapping
    public ResponseEntity<?> createCategory(
            @Valid @RequestBody CategoryRequest request,
            Authentication authentication) {
        try {
            String userEmail = authentication.getName();
            CategoryResponse category = categoryService.createCategory(userEmail, request);
            return ResponseEntity.status(HttpStatus.CREATED).body(category);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new com.example.todo.dto.ErrorResponse(e.getMessage()));
        }
    }
    
    @GetMapping
    public ResponseEntity<Map<String, List<CategoryResponse>>> getAllCategories(Authentication authentication) {
        String userEmail = authentication.getName();
        List<CategoryResponse> categories = categoryService.getAllCategories(userEmail);
        Map<String, List<CategoryResponse>> response = new HashMap<>();
        response.put("categories", categories);
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCategory(
            @PathVariable Long id,
            @Valid @RequestBody CategoryRequest request,
            Authentication authentication) {
        try {
            String userEmail = authentication.getName();
            CategoryResponse category = categoryService.updateCategory(userEmail, id, request);
            return ResponseEntity.ok(category);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new com.example.todo.dto.ErrorResponse(e.getMessage()));
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCategory(
            @PathVariable Long id,
            Authentication authentication) {
        try {
            String userEmail = authentication.getName();
            categoryService.deleteCategory(userEmail, id);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Category deleted successfully");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new com.example.todo.dto.ErrorResponse(e.getMessage()));
        }
    }
}

