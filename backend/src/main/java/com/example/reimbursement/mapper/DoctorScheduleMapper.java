package com.example.reimbursement.mapper;

import com.example.reimbursement.entity.DoctorSchedule;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface DoctorScheduleMapper {
    @Select("SELECT ds.*, d.name as doctorName, dept.name as departmentName FROM doctor_schedule ds " +
            "LEFT JOIN doctor d ON ds.doctor_id = d.id " +
            "LEFT JOIN department dept ON d.department_id = dept.id " +
            "WHERE ds.doctor_id = #{doctorId} AND ds.date >= CURRENT_DATE ORDER BY ds.date, ds.time_slot")
    List<DoctorSchedule> findByDoctorId(Long doctorId);

    @Select("SELECT ds.*, d.name as doctorName, dept.name as departmentName FROM doctor_schedule ds " +
            "LEFT JOIN doctor d ON ds.doctor_id = d.id " +
            "LEFT JOIN department dept ON d.department_id = dept.id " +
            "WHERE ds.date BETWEEN #{startDate} AND #{endDate} ORDER BY ds.date, ds.time_slot")
    List<DoctorSchedule> findByDateRange(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    @Select("SELECT * FROM doctor_schedule WHERE id = #{id}")
    DoctorSchedule findById(Long id);

    @Insert("INSERT INTO doctor_schedule (doctor_id, date, time_slot, max_patients, booked_count) VALUES (#{doctorId}, #{date}, #{timeSlot}, #{maxPatients}, #{bookedCount})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(DoctorSchedule schedule);

    @Update("UPDATE doctor_schedule SET max_patients = #{maxPatients} WHERE id = #{id}")
    int update(DoctorSchedule schedule);

    @Update("UPDATE doctor_schedule SET booked_count = booked_count + 1 WHERE id = #{id} AND booked_count < max_patients")
    int incrementBookedCount(Long id);

    @Update("UPDATE doctor_schedule SET booked_count = booked_count - 1 WHERE id = #{id} AND booked_count > 0")
    int decrementBookedCount(Long id);

    @Delete("DELETE FROM doctor_schedule WHERE id = #{id}")
    int delete(Long id);
}
