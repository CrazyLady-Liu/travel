package com.example.reimbursement.mapper;

import com.example.reimbursement.entity.Appointment;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface AppointmentMapper {
    @Select("SELECT a.*, u.name as userName, d.name as doctorName, dept.name as departmentName FROM appointment a " +
            "LEFT JOIN users u ON a.user_id = u.id " +
            "LEFT JOIN doctor d ON a.doctor_id = d.id " +
            "LEFT JOIN department dept ON a.department_id = dept.id " +
            "WHERE a.user_id = #{userId} ORDER BY a.appointment_date DESC, a.created_at DESC")
    List<Appointment> findByUserId(Long userId);

    @Select("SELECT a.*, u.name as userName, d.name as doctorName, dept.name as departmentName FROM appointment a " +
            "LEFT JOIN users u ON a.user_id = u.id " +
            "LEFT JOIN doctor d ON a.doctor_id = d.id " +
            "LEFT JOIN department dept ON a.department_id = dept.id " +
            "ORDER BY a.appointment_date DESC, a.created_at DESC")
    List<Appointment> findAll();

    @Select("<script>" +
            "SELECT a.*, u.name as userName, d.name as doctorName, dept.name as departmentName FROM appointment a " +
            "LEFT JOIN users u ON a.user_id = u.id " +
            "LEFT JOIN doctor d ON a.doctor_id = d.id " +
            "LEFT JOIN department dept ON a.department_id = dept.id " +
            "<where>" +
            "<if test='userId != null'>AND a.user_id = #{userId}</if>" +
            "<if test='doctorId != null'>AND a.doctor_id = #{doctorId}</if>" +
            "<if test='departmentId != null'>AND a.department_id = #{departmentId}</if>" +
            "<if test='status != null'>AND a.status = #{status}</if>" +
            "<if test='startDate != null'>AND a.appointment_date &gt;= #{startDate}</if>" +
            "<if test='endDate != null'>AND a.appointment_date &lt;= #{endDate}</if>" +
            "</where>" +
            "ORDER BY a.appointment_date DESC, a.created_at DESC" +
            "</script>")
    List<Appointment> findByFilters(@Param("userId") Long userId,
                                    @Param("doctorId") Long doctorId,
                                    @Param("departmentId") Long departmentId,
                                    @Param("status") String status,
                                    @Param("startDate") LocalDate startDate,
                                    @Param("endDate") LocalDate endDate);

    @Select("SELECT a.*, u.name as userName, d.name as doctorName, dept.name as departmentName FROM appointment a " +
            "LEFT JOIN users u ON a.user_id = u.id " +
            "LEFT JOIN doctor d ON a.doctor_id = d.id " +
            "LEFT JOIN department dept ON a.department_id = dept.id " +
            "WHERE a.id = #{id}")
    Appointment findById(Long id);

    @Insert("INSERT INTO appointment (user_id, doctor_id, department_id, schedule_id, appointment_date, time_slot, status, remark) " +
            "VALUES (#{userId}, #{doctorId}, #{departmentId}, #{scheduleId}, #{appointmentDate}, #{timeSlot}, #{status}, #{remark})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Appointment appointment);

    @Update("UPDATE appointment SET status = #{status} WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") String status);

    @Update("UPDATE appointment SET remark = #{remark} WHERE id = #{id}")
    int updateRemark(@Param("id") Long id, @Param("remark") String remark);

    @Delete("DELETE FROM appointment WHERE id = #{id}")
    int delete(Long id);
}
