package com.dogwalking.service;

import com.dogwalking.entity.Pet;
import com.dogwalking.mapper.PetMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {
    
    private final PetMapper petMapper;
    
    public PetService(PetMapper petMapper) {
        this.petMapper = petMapper;
    }
    
    public List<Pet> getPetsByOwnerId(Long ownerId) {
        return petMapper.findByOwnerId(ownerId);
    }
    
    public Pet getPetById(Long id) {
        return petMapper.findById(id);
    }
    
    public Pet createPet(Pet pet) {
        petMapper.insert(pet);
        return petMapper.findById(pet.getId());
    }
    
    public Pet updatePet(Long id, Pet pet) {
        Pet existingPet = petMapper.findById(id);
        if (existingPet == null) {
            throw new RuntimeException("宠物不存在");
        }
        
        pet.setId(id);
        petMapper.update(pet);
        return petMapper.findById(id);
    }
    
    public void deletePet(Long id) {
        petMapper.delete(id);
    }
}