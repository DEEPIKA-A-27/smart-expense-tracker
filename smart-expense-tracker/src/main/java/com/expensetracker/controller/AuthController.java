package com.expensetracker.controller;

import com.expensetracker.dto.UserLoginDTO;
import com.expensetracker.dto.UserRegisterDTO;
import com.expensetracker.model.User;
import com.expensetracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserRegisterDTO registerDTO) {
        try {
            User user = userService.register(registerDTO);
            return ResponseEntity.ok(new ApiResponse("User registered successfully", user.getId()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Registration failed: " + e.getMessage(), null));
        }
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserLoginDTO loginDTO) {
        try {
            User user = userService.login(loginDTO);
            return ResponseEntity.ok(new LoginResponse("Login successful", user.getId(), user.getUsername(), user.getFullName()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Login failed: " + e.getMessage(), null));
        }
    }
    
    public static class ApiResponse {
        public String message;
        public Object data;
        
        public ApiResponse(String message, Object data) {
            this.message = message;
            this.data = data;
        }
        
        public String getMessage() {
            return message;
        }
        
        public Object getData() {
            return data;
        }
    }
    
    public static class LoginResponse {
        public String message;
        public Long userId;
        public String username;
        public String fullName;
        
        public LoginResponse(String message, Long userId, String username, String fullName) {
            this.message = message;
            this.userId = userId;
            this.username = username;
            this.fullName = fullName;
        }
        
        public String getMessage() {
            return message;
        }
        
        public Long getUserId() {
            return userId;
        }
        
        public String getUsername() {
            return username;
        }
        
        public String getFullName() {
            return fullName;
        }
    }
}
