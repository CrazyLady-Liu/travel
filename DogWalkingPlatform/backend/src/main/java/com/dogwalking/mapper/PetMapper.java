package com.dogwalking.mapper;

import com.dogwalking.entity.Pet;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PetMapper {
    
    @Select("SELECT * FROM pets WHERE owner_id = #{ownerId}")
    List<Pet> findByOwnerId(Long ownerId);
    
    @Select("SELECT * FROM pets WHERE id = #{id}")
    Pet findById(Long id);
    
    @Insert("INSERT INTO pets (owner_id, name, type, breed, age, gender, weight, avatar, personality, special_needs) " +
            "VALUES (#{ownerId}, #{name}, #{type}, #{breed}, #{age}, #{gender}, #{weight}, #{avatar}, #{personality}, #{specialNeeds})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Pet pet);
    
    @Update("UPDATE pets SET name = #{name}, type = #{type}, breed = #{breed}, age = #{age}, " +
            "gender = #{gender}, weight = #{weight}, avatar = #{avatar}, personality = #{personality}, " +
            "special_needs = #{specialNeeds} WHERE id = #{id}")
    int update(Pet pet);
    
    @Delete("DELETE FROM pets WHERE id = #{id}")
    int delete(Long id);
}