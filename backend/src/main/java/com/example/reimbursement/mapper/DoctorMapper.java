package com.example.reimbursement.mapper;

import com.example.reimbursement.entity.Doctor;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DoctorMapper {
    @Select("SELECT d.*, dept.name as departmentName FROM doctor d LEFT JOIN department dept ON d.department_id = dept.id ORDER BY d.id")
    List<Doctor> findAll();

    @Select("SELECT d.*, dept.name as departmentName FROM doctor d LEFT JOIN department dept ON d.department_id = dept.id WHERE d.department_id = #{departmentId} ORDER BY d.id")
    List<Doctor> findByDepartmentId(Long departmentId);

    @Select("SELECT d.*, dept.name as departmentName FROM doctor d LEFT JOIN department dept ON d.department_id = dept.id WHERE d.id = #{id}")
    Doctor findById(Long id);

    @Insert("INSERT INTO doctor (name, department_id, title, avatar, description) VALUES (#{name}, #{departmentId}, #{title}, #{avatar}, #{description})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Doctor doctor);

    @Update("UPDATE doctor SET name = #{name}, department_id = #{departmentId}, title = #{title}, avatar = #{avatar}, description = #{description} WHERE id = #{id}")
    int update(Doctor doctor);

    @Delete("DELETE FROM doctor WHERE id = #{id}")
    int delete(Long id);
}
