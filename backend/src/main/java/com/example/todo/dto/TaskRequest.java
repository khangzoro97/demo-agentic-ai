package com.example.todo.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TaskRequest {
    @Size(min = 1, max = 200, message = "Title must be between 1 and 200 characters")
    private String title;
    
    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    private String description;
    
    private Boolean completed;
    
    private Long categoryId;
}

