package com.example.reimbursement.service;

import com.example.reimbursement.entity.VisitorRecord;
import com.example.reimbursement.mapper.VisitorRecordMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class VisitorRecordService {
    @Autowired
    private VisitorRecordMapper visitorRecordMapper;

    public VisitorRecord create(VisitorRecord record, Long userId) {
        record.setStatus("VISITING");
        record.setCreatedBy(userId);
        visitorRecordMapper.insert(record);
        return record;
    }

    public VisitorRecord update(Long id, VisitorRecord record) {
        VisitorRecord existing = visitorRecordMapper.selectById(id);
        if (existing == null) {
            throw new RuntimeException("记录不存在");
        }
        record.setId(id);
        visitorRecordMapper.update(record);
        return visitorRecordMapper.selectById(id);
    }

    public VisitorRecord checkOut(Long id) {
        VisitorRecord record = visitorRecordMapper.selectById(id);
        if (record == null) {
            throw new RuntimeException("记录不存在");
        }
        if ("LEFT".equals(record.getStatus())) {
            throw new RuntimeException("访客已签离");
        }
        visitorRecordMapper.updateLeaveTime(id, LocalDateTime.now());
        return visitorRecordMapper.selectById(id);
    }

    public void delete(Long id) {
        visitorRecordMapper.deleteById(id);
    }

    public VisitorRecord getById(Long id) {
        return visitorRecordMapper.selectById(id);
    }

    public List<VisitorRecord> getAll() {
        return visitorRecordMapper.selectAll();
    }

    public List<VisitorRecord> search(String visitorName, String visitedPerson, String status) {
        return visitorRecordMapper.search(visitorName, visitedPerson, status);
    }
}
