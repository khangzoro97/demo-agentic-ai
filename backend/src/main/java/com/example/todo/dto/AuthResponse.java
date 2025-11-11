package com.example.todo.dto;

import com.example.todo.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private UserResponse user;
    
    public AuthResponse(String token, User user) {
        this.token = token;
        this.user = new UserResponse(user.getId(), user.getEmail(), user.getName());
    }
    
    @Data
    @AllArgsConstructor
    public static class UserResponse {
        private Long id;
        private String email;
        private String name;
    }
}

