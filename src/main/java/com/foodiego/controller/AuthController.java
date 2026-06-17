package com.foodiego.controller;

import com.foodiego.dto.*;
import com.foodiego.entity.User;
import com.foodiego.entity.Admin;
import com.foodiego.security.JwtUtil;
import com.foodiego.service.UserService;
import com.foodiego.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private AdminService adminService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> registerUser(@Valid @RequestBody RegisterRequest request) {
        try {
            User user = new User();
            user.setName(request.getName());
            user.setEmail(request.getEmail());
            user.setPhone(request.getPhone());
            user.setPassword(request.getPassword());
            
            User savedUser = userService.registerUser(user);
            UserResponse response = new UserResponse(
                savedUser.getUserId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getPhone()
            );
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("User registered successfully", response));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(400, e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> loginUser(@Valid @RequestBody LoginRequest request) {
        Optional<User> user = userService.loginUser(request.getEmail(), request.getPassword());
        if (user.isPresent()) {
            String token = jwtUtil.generateToken(user.get().getEmail(), "USER");
            AuthResponse response = new AuthResponse(
                token,
                "Bearer",
                user.get().getUserId(),
                user.get().getEmail(),
                "USER"
            );
            return ResponseEntity.ok(ApiResponse.success("Login successful", response));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
            .body(ApiResponse.error(401, "Invalid email or password"));
    }

    @PostMapping("/admin-login")
    public ResponseEntity<ApiResponse<AuthResponse>> loginAdmin(@Valid @RequestBody LoginRequest request) {
        Optional<Admin> admin = adminService.loginAdmin(request.getEmail(), request.getPassword());
        if (admin.isPresent()) {
            String token = jwtUtil.generateToken(admin.get().getEmail(), "ADMIN");
            AuthResponse response = new AuthResponse(
                token,
                "Bearer",
                admin.get().getAdminId(),
                admin.get().getEmail(),
                "ADMIN"
            );
            return ResponseEntity.ok(ApiResponse.success("Admin login successful", response));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
            .body(ApiResponse.error(401, "Invalid email or password"));
    }
}
