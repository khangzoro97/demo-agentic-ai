package com.example.todo.dto;

import com.example.todo.entity.Task;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponse {
    private Long id;
    private String title;
    private String description;
    private Boolean completed;
    private Long userId;
    private Long categoryId;
    private CategoryInfo category;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    public TaskResponse(Task task) {
        this.id = task.getId();
        this.title = task.getTitle();
        this.description = task.getDescription();
        this.completed = task.getCompleted();
        this.userId = task.getUser().getId();
        this.categoryId = task.getCategory() != null ? task.getCategory().getId() : null;
        if (task.getCategory() != null) {
            this.category = new CategoryInfo(
                task.getCategory().getId(),
                task.getCategory().getName(),
                task.getCategory().getColor()
            );
        }
        this.createdAt = task.getCreatedAt();
        this.updatedAt = task.getUpdatedAt();
    }
    
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class CategoryInfo {
        private Long id;
        private String name;
        private String color;
    }
}

