package com.pets.mapper;

import com.pets.entity.PetUser;
import org.apache.ibatis.annotations.*;

@Mapper
public interface PetUserMapper {

    @Select("SELECT * FROM pet_users WHERE phone = #{phone}")
    PetUser findByPhone(String phone);

    @Select("SELECT * FROM pet_users WHERE id = #{id}")
    PetUser findById(Long id);

    @Insert("INSERT INTO pet_users (phone, password, nickname, gender, address, bio) VALUES (#{phone}, #{password}, #{nickname}, #{gender}, #{address}, #{bio})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(PetUser user);

    @Update("UPDATE pet_users SET nickname=#{nickname}, avatar=#{avatar}, gender=#{gender}, address=#{address}, bio=#{bio} WHERE id=#{id}")
    int update(PetUser user);
}
