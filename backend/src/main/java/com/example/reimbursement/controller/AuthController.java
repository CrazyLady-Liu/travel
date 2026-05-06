package com.example.reimbursement.controller;

import com.example.reimbursement.dto.Result;
import com.example.reimbursement.entity.User;
import com.example.reimbursement.service.AuthService;
import com.example.reimbursement.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Map<String, String> request) {
        String account = request.get("account");
        String code = request.get("code");
        return authService.login(account, code);
    }

    @PostMapping("/send-code")
    public Result<String> sendCode(@RequestBody Map<String, String> request) {
        String phone = request.get("phone");
        return authService.sendCode(phone);
    }

    @GetMapping("/user-info")
    public Result<User> getUserInfo(@RequestHeader("Authorization") String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        Long userId = jwtUtil.getUserIdFromToken(token);
        return authService.getUserInfo(userId);
    }
}
