package com.pets.controller;

import com.pets.dto.Result;
import com.pets.entity.PetUser;
import com.pets.service.PetUserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class PetUserController {

    private final PetUserService userService;

    public PetUserController(PetUserService userService) {
        this.userService = userService;
    }

    @GetMapping("/profile")
    public Result<PetUser> getProfile(Authentication auth) {
        Long userId = (Long) auth.getPrincipal();
        return Result.success(userService.getUserById(userId));
    }

    @PutMapping("/profile")
    public Result<PetUser> updateProfile(Authentication auth, @RequestBody PetUser user) {
        Long userId = (Long) auth.getPrincipal();
        return Result.success(userService.updateUser(userId, user));
    }
}
