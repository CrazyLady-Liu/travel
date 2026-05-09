package com.example.reimbursement.mapper;

import com.example.reimbursement.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;

@Mapper
public interface UserMapper {
    @Select("SELECT * FROM sys_user WHERE employee_no = #{employeeNo}")
    User selectByEmployeeNo(@Param("employeeNo") String employeeNo);

    @Select("SELECT * FROM sys_user WHERE phone = #{phone}")
    User selectByPhone(@Param("phone") String phone);

    @Select("SELECT * FROM sys_user WHERE id = #{id}")
    User selectById(@Param("id") Long id);

    @Insert("INSERT INTO sys_user (employee_no, name, phone, password, department, position, role) " +
            "VALUES (#{employeeNo}, #{name}, #{phone}, #{password}, #{department}, #{position}, #{role})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);
}
