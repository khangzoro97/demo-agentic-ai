package com.example.todo.dto;

import com.example.todo.entity.Category;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryResponse {
    private Long id;
    private String name;
    private String color;
    private String description;
    private Long userId;
    private Long taskCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    public CategoryResponse(Category category) {
        this.id = category.getId();
        this.name = category.getName();
        this.color = category.getColor();
        this.description = category.getDescription();
        this.userId = category.getUser().getId();
        this.taskCount = category.getTasks() != null ? (long) category.getTasks().size() : 0L;
        this.createdAt = category.getCreatedAt();
        this.updatedAt = category.getUpdatedAt();
    }
    
    public CategoryResponse(Category category, Long taskCount) {
        this.id = category.getId();
        this.name = category.getName();
        this.color = category.getColor();
        this.description = category.getDescription();
        this.userId = category.getUser().getId();
        this.taskCount = taskCount;
        this.createdAt = category.getCreatedAt();
        this.updatedAt = category.getUpdatedAt();
    }
}

