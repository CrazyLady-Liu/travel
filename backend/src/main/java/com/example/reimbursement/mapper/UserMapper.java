package com.example.reimbursement.mapper;

import com.example.reimbursement.entity.User;
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserMapper {
    @Select("SELECT * FROM users WHERE phone = #{phone}")
    User findByPhone(String phone);

    @Select("SELECT * FROM users WHERE id = #{id}")
    User findById(Long id);

    @Insert("INSERT INTO users (phone, password, name, id_card, role) VALUES (#{phone}, #{password}, #{name}, #{idCard}, #{role})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    @Update("UPDATE users SET name = #{name}, id_card = #{idCard} WHERE id = #{id}")
    int update(User user);
}
