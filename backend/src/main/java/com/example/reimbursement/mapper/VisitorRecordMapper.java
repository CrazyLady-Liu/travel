package com.example.reimbursement.mapper;

import com.example.reimbursement.entity.VisitorRecord;
import org.apache.ibatis.annotations.*;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface VisitorRecordMapper {
    @Insert("INSERT INTO visitor_record (visitor_name, visitor_phone, visitor_id_card, visitor_company, visited_person, visited_department, visit_reason, visit_time, status, remark, created_by) " +
            "VALUES (#{visitorName}, #{visitorPhone}, #{visitorIdCard}, #{visitorCompany}, #{visitedPerson}, #{visitedDepartment}, #{visitReason}, #{visitTime}, #{status}, #{remark}, #{createdBy})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(VisitorRecord record);

    @Update("UPDATE visitor_record SET visitor_name = #{visitorName}, visitor_phone = #{visitorPhone}, visitor_id_card = #{visitorIdCard}, " +
            "visitor_company = #{visitorCompany}, visited_person = #{visitedPerson}, visited_department = #{visitedDepartment}, " +
            "visit_reason = #{visitReason}, visit_time = #{visitTime}, remark = #{remark} WHERE id = #{id}")
    int update(VisitorRecord record);

    @Update("UPDATE visitor_record SET leave_time = #{leaveTime}, status = 'LEFT' WHERE id = #{id}")
    int updateLeaveTime(@Param("id") Long id, @Param("leaveTime") LocalDateTime leaveTime);

    @Delete("DELETE FROM visitor_record WHERE id = #{id}")
    int deleteById(Long id);

    @Select("SELECT * FROM visitor_record WHERE id = #{id}")
    VisitorRecord selectById(Long id);

    @Select("SELECT * FROM visitor_record ORDER BY visit_time DESC")
    List<VisitorRecord> selectAll();

    @Select("<script>" +
            "SELECT * FROM visitor_record " +
            "<where>" +
            "<if test='visitorName != null and visitorName != \"\"'> AND visitor_name LIKE CONCAT('%', #{visitorName}, '%')</if>" +
            "<if test='visitedPerson != null and visitedPerson != \"\"'> AND visited_person LIKE CONCAT('%', #{visitedPerson}, '%')</if>" +
            "<if test='status != null and status != \"\"'> AND status = #{status}</if>" +
            "</where>" +
            "ORDER BY visit_time DESC" +
            "</script>")
    List<VisitorRecord> search(@Param("visitorName") String visitorName, @Param("visitedPerson") String visitedPerson, @Param("status") String status);
}
