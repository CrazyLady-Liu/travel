package com.pets.service;

import com.pets.entity.PetInfo;
import com.pets.mapper.PetInfoMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetInfoService {

    private final PetInfoMapper petMapper;

    public PetInfoService(PetInfoMapper petMapper) {
        this.petMapper = petMapper;
    }

    public List<PetInfo> getMyPets(Long ownerId) {
        return petMapper.findByOwnerId(ownerId);
    }

    public PetInfo createPet(PetInfo pet) {
        petMapper.insert(pet);
        return petMapper.findById(pet.getId());
    }

    public PetInfo updatePet(Long id, PetInfo pet) {
        pet.setId(id);
        petMapper.update(pet);
        return petMapper.findById(id);
    }

    public void deletePet(Long id) {
        petMapper.delete(id);
    }
}
