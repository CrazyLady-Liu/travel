package com.example.reimbursement.mapper;

import com.example.reimbursement.entity.PropertyUser;
import org.apache.ibatis.annotations.*;

@Mapper
public interface PropertyUserMapper {
    @Insert("INSERT INTO property_user (username, password, name, phone, role) VALUES (#{username}, #{password}, #{name}, #{phone}, #{role})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(PropertyUser user);

    @Select("SELECT * FROM property_user WHERE username = #{username}")
    PropertyUser selectByUsername(String username);

    @Select("SELECT * FROM property_user WHERE id = #{id}")
    PropertyUser selectById(Long id);

    @Delete("DELETE FROM property_user WHERE username = #{username}")
    int deleteByUsername(String username);
}
