package com.pets.mapper;

import com.pets.entity.PetInfo;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PetInfoMapper {

    @Select("SELECT * FROM pet_info WHERE owner_id = #{ownerId}")
    List<PetInfo> findByOwnerId(Long ownerId);

    @Select("SELECT * FROM pet_info WHERE id = #{id}")
    PetInfo findById(Long id);

    @Insert("INSERT INTO pet_info (owner_id, pet_name, pet_type, breed, age, gender, weight, personality, special_needs) " +
            "VALUES (#{ownerId}, #{petName}, #{petType}, #{breed}, #{age}, #{gender}, #{weight}, #{personality}, #{specialNeeds})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(PetInfo pet);

    @Update("UPDATE pet_info SET pet_name=#{petName}, pet_type=#{petType}, breed=#{breed}, age=#{age}, gender=#{gender}, weight=#{weight}, personality=#{personality}, special_needs=#{specialNeeds} WHERE id=#{id}")
    int update(PetInfo pet);

    @Delete("DELETE FROM pet_info WHERE id=#{id}")
    int delete(Long id);
}
