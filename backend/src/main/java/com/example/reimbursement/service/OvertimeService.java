package com.example.reimbursement.service;

import com.example.reimbursement.dto.Result;
import com.example.reimbursement.entity.OvertimeRecord;
import com.example.reimbursement.mapper.OvertimeRecordMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OvertimeService {
    private final OvertimeRecordMapper overtimeRecordMapper;

    public Result<List<OvertimeRecord>> getOvertimeList(Long userId) {
        List<OvertimeRecord> records = overtimeRecordMapper.selectByUserId(userId);
        return Result.success(records);
    }

    public Result<OvertimeRecord> getOvertimeDetail(Long id) {
        OvertimeRecord record = overtimeRecordMapper.selectById(id);
        if (record == null) {
            return Result.error("记录不存在");
        }
        return Result.success(record);
    }

    public Result<OvertimeRecord> createOvertime(OvertimeRecord record, Long userId) {
        record.setUserId(userId);
        record.setStatus("PENDING");

        Duration duration = Duration.between(record.getStartTime(), record.getEndTime());
        double hours = duration.toMinutes() / 60.0;
        record.setDuration(BigDecimal.valueOf(hours));

        overtimeRecordMapper.insert(record);
        return Result.success("加班记录创建成功", record);
    }

    public Result<List<OvertimeRecord>> getApprovedOvertimeList(Long userId) {
        List<OvertimeRecord> records = overtimeRecordMapper.selectApprovedByUserId(userId);
        return Result.success(records);
    }
}
