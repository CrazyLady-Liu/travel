package com.example.reimbursement.mapper;

import com.example.reimbursement.entity.OvertimeRecord;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OvertimeRecordMapper {
    @Insert("INSERT INTO overtime_record (user_id, overtime_date, start_time, end_time, duration, reason, status, created_at, updated_at) " +
            "VALUES (#{userId}, #{overtimeDate}, #{startTime}, #{endTime}, #{duration}, #{reason}, #{status}, NOW(), NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(OvertimeRecord record);

    @Select("SELECT * FROM overtime_record WHERE user_id = #{userId} ORDER BY created_at DESC")
    List<OvertimeRecord> selectByUserId(@Param("userId") Long userId);

    @Select("SELECT * FROM overtime_record WHERE id = #{id}")
    OvertimeRecord selectById(@Param("id") Long id);

    @Select("SELECT * FROM overtime_record WHERE user_id = #{userId} AND status = 'APPROVED' ORDER BY created_at DESC")
    List<OvertimeRecord> selectApprovedByUserId(@Param("userId") Long userId);
}
