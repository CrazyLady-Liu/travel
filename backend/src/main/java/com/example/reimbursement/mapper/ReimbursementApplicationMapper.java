package com.example.reimbursement.mapper;

import com.example.reimbursement.entity.ReimbursementApplication;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ReimbursementApplicationMapper {
    @Insert("INSERT INTO reimbursement_application (application_no, user_id, overtime_record_id, taxi_company, taxi_no, " +
            "start_location, end_location, travel_time, amount, receipt_urls, remark, status, current_step, created_at, updated_at) " +
            "VALUES (#{applicationNo}, #{userId}, #{overtimeRecordId}, #{taxiCompany}, #{taxiNo}, #{startLocation}, " +
            "#{endLocation}, #{travelTime}, #{amount}, #{receiptUrls}, #{remark}, #{status}, #{currentStep}, NOW(), NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(ReimbursementApplication application);

    @Select("SELECT * FROM reimbursement_application WHERE user_id = #{userId} ORDER BY created_at DESC")
    List<ReimbursementApplication> selectByUserId(@Param("userId") Long userId);

    @Select("SELECT * FROM reimbursement_application WHERE id = #{id}")
    ReimbursementApplication selectById(@Param("id") Long id);

    @Update("UPDATE reimbursement_application SET receipt_urls = #{receiptUrls}, updated_at = NOW() WHERE id = #{id}")
    int updateReceiptUrls(@Param("id") Long id, @Param("receiptUrls") String receiptUrls);

    @Update("UPDATE reimbursement_application SET status = #{status}, updated_at = NOW() WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") String status);

    @Select("SELECT * FROM overtime_record WHERE id = #{id}")
    ReimbursementApplication selectOvertimeRecordById(@Param("id") Long id);
}
