package com.example.reimbursement.controller;

import com.example.reimbursement.dto.Result;
import com.example.reimbursement.entity.User;
import com.example.reimbursement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Map<String, String> params) {
        String phone = params.get("phone");
        String password = params.get("password");
        return Result.success(userService.login(phone, password));
    }

    @PostMapping("/register")
    public Result<Map<String, Object>> register(@RequestBody Map<String, String> params) {
        String phone = params.get("phone");
        String password = params.get("password");
        String name = params.get("name");
        String idCard = params.get("idCard");
        return Result.success(userService.register(phone, password, name, idCard));
    }

    @GetMapping("/profile")
    public Result<User> getProfile(@RequestAttribute("userId") Long userId) {
        User user = userService.getUserById(userId);
        user.setPassword(null);
        return Result.success(user);
    }

    @PutMapping("/profile")
    public Result<User> updateProfile(@RequestAttribute("userId") Long userId, @RequestBody Map<String, String> params) {
        String name = params.get("name");
        String idCard = params.get("idCard");
        return Result.success(userService.updateUser(userId, name, idCard));
    }
}
