package com.dogwalking.controller;

import com.dogwalking.dto.LoginRequest;
import com.dogwalking.dto.LoginResponse;
import com.dogwalking.dto.RegisterRequest;
import com.dogwalking.dto.Result;
import com.dogwalking.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    private final UserService userService;
    
    public AuthController(UserService userService) {
        this.userService = userService;
    }
    
    @PostMapping("/login")
    public Result<LoginResponse> login(@RequestBody LoginRequest request) {
        return Result.success(userService.login(request));
    }
    
    @PostMapping("/register")
    public Result<LoginResponse> register(@RequestBody RegisterRequest request) {
        return Result.success(userService.register(request));
    }
}