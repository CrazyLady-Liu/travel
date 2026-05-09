package com.pets.controller;

import com.pets.dto.LoginReq;
import com.pets.dto.LoginRes;
import com.pets.dto.Result;
import com.pets.service.PetUserService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final PetUserService userService;

    public AuthController(PetUserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public Result<LoginRes> login(@RequestBody LoginReq req) {
        return Result.success(userService.login(req));
    }

    @PostMapping("/register")
    public Result<LoginRes> register(@RequestBody Map<String, String> params) {
        LoginReq req = new LoginReq();
        req.setPhone(params.get("phone"));
        req.setPassword(params.get("password"));
        return Result.success(userService.register(req, params.get("nickname")));
    }
}
