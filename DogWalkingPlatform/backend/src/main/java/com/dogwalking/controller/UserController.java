package com.dogwalking.controller;

import com.dogwalking.dto.Result;
import com.dogwalking.entity.User;
import com.dogwalking.service.UserService;
import com.dogwalking.util.JwtUtil;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {
    
    private final UserService userService;
    private final JwtUtil jwtUtil;
    
    public UserController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }
    
    @GetMapping("/profile")
    public Result<User> getProfile(Authentication authentication) {
        Long userId = (Long) authentication.getPrincipal();
        return Result.success(userService.getUserById(userId));
    }
    
    @PutMapping("/profile")
    public Result<User> updateProfile(Authentication authentication, @RequestBody User user) {
        Long userId = (Long) authentication.getPrincipal();
        return Result.success(userService.updateUser(userId, user));
    }
}