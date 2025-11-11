package com.example.todo.service;

import com.example.todo.dto.TaskRequest;
import com.example.todo.dto.TaskResponse;
import com.example.todo.entity.Category;
import com.example.todo.entity.Task;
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
public class TaskService {
    
    @Autowired
    private TaskRepository taskRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    public TaskResponse createTask(String userEmail, TaskRequest request) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCompleted(request.getCompleted() != null ? request.getCompleted() : false);
        task.setUser(user);
        
        // Set category if provided
        if (request.getCategoryId() != null) {
            Category category = categoryRepository.findByIdAndUserId(request.getCategoryId(), user.getId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            task.setCategory(category);
        }
        
        task = taskRepository.save(task);
        return new TaskResponse(task);
    }
    
    public List<TaskResponse> getAllTasks(String userEmail, Long categoryId) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        
        List<Task> tasks;
        if (categoryId != null) {
            // Verify category belongs to user
            Category category = categoryRepository.findByIdAndUserId(categoryId, user.getId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            tasks = taskRepository.findByUserIdAndCategoryId(user.getId(), categoryId);
        } else {
            tasks = taskRepository.findByUserId(user.getId());
        }
        
        return tasks.stream()
                .map(TaskResponse::new)
                .collect(Collectors.toList());
    }
    
    public TaskResponse updateTask(String userEmail, Long taskId, TaskRequest request) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        
        if (!task.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized: Task does not belong to user");
        }
        
        if (request.getTitle() != null) {
            task.setTitle(request.getTitle());
        }
        if (request.getDescription() != null) {
            task.setDescription(request.getDescription());
        }
        if (request.getCompleted() != null) {
            task.setCompleted(request.getCompleted());
        }
        
        // Update category if provided
        if (request.getCategoryId() != null) {
            Category category = categoryRepository.findByIdAndUserId(request.getCategoryId(), user.getId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            task.setCategory(category);
        } else if (request.getCategoryId() == null && task.getCategory() != null) {
            // Remove category if categoryId is explicitly set to null
            task.setCategory(null);
        }
        
        task = taskRepository.save(task);
        return new TaskResponse(task);
    }
    
    public void deleteTask(String userEmail, Long taskId) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        
        if (!task.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized: Task does not belong to user");
        }
        
        taskRepository.delete(task);
    }
}

