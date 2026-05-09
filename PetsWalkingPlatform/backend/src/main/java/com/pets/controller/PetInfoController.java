package com.pets.controller;

import com.pets.dto.Result;
import com.pets.entity.PetInfo;
import com.pets.service.PetInfoService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
public class PetInfoController {

    private final PetInfoService petService;

    public PetInfoController(PetInfoService petService) {
        this.petService = petService;
    }

    @GetMapping("/my")
    public Result<List<PetInfo>> getMyPets(Authentication auth) {
        Long userId = (Long) auth.getPrincipal();
        return Result.success(petService.getMyPets(userId));
    }

    @PostMapping
    public Result<PetInfo> createPet(Authentication auth, @RequestBody PetInfo pet) {
        Long userId = (Long) auth.getPrincipal();
        pet.setOwnerId(userId);
        return Result.success(petService.createPet(pet));
    }

    @PutMapping("/{id}")
    public Result<PetInfo> updatePet(@PathVariable Long id, @RequestBody PetInfo pet) {
        return Result.success(petService.updatePet(id, pet));
    }

    @DeleteMapping("/{id}")
    public Result<Void> deletePet(@PathVariable Long id) {
        petService.deletePet(id);
        return Result.success();
    }
}
