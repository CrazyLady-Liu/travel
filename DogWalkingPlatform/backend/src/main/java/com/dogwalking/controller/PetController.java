package com.dogwalking.controller;

import com.dogwalking.dto.Result;
import com.dogwalking.entity.Pet;
import com.dogwalking.service.PetService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
public class PetController {
    
    private final PetService petService;
    
    public PetController(PetService petService) {
        this.petService = petService;
    }
    
    @GetMapping("/my")
    public Result<List<Pet>> getMyPets(Authentication authentication) {
        Long userId = (Long) authentication.getPrincipal();
        return Result.success(petService.getPetsByOwnerId(userId));
    }
    
    @GetMapping("/{id}")
    public Result<Pet> getPetById(@PathVariable Long id) {
        return Result.success(petService.getPetById(id));
    }
    
    @PostMapping
    public Result<Pet> createPet(Authentication authentication, @RequestBody Pet pet) {
        Long userId = (Long) authentication.getPrincipal();
        pet.setOwnerId(userId);
        return Result.success(petService.createPet(pet));
    }
    
    @PutMapping("/{id}")
    public Result<Pet> updatePet(@PathVariable Long id, @RequestBody Pet pet) {
        return Result.success(petService.updatePet(id, pet));
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deletePet(@PathVariable Long id) {
        petService.deletePet(id);
        return Result.success();
    }
}