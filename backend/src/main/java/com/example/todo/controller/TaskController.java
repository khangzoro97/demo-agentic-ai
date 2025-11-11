package com.example.todo.controller;

import com.example.todo.dto.TaskRequest;
import com.example.todo.dto.TaskResponse;
import com.example.todo.service.TaskService;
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
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:3000")
public class TaskController {
    
    @Autowired
    private TaskService taskService;
    
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
            @Valid @RequestBody TaskRequest request,
            Authentication authentication) {
        String userEmail = authentication.getName();
        TaskResponse task = taskService.createTask(userEmail, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }
    
    @GetMapping
    public ResponseEntity<Map<String, List<TaskResponse>>> getAllTasks(
            @RequestParam(required = false) Long categoryId,
            Authentication authentication) {
        String userEmail = authentication.getName();
        List<TaskResponse> tasks = taskService.getAllTasks(userEmail, categoryId);
        Map<String, List<TaskResponse>> response = new HashMap<>();
        response.put("tasks", tasks);
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequest request,
            Authentication authentication) {
        try {
            String userEmail = authentication.getName();
            TaskResponse task = taskService.updateTask(userEmail, id, request);
            return ResponseEntity.ok(task);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new com.example.todo.dto.ErrorResponse(e.getMessage()));
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(
            @PathVariable Long id,
            Authentication authentication) {
        try {
            String userEmail = authentication.getName();
            taskService.deleteTask(userEmail, id);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Task deleted successfully");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new com.example.todo.dto.ErrorResponse(e.getMessage()));
        }
    }
}

