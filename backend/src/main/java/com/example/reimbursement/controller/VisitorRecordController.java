package com.example.reimbursement.controller;

import com.example.reimbursement.dto.Result;
import com.example.reimbursement.entity.VisitorRecord;
import com.example.reimbursement.service.VisitorRecordService;
import com.example.reimbursement.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/visitor")
@CrossOrigin(origins = "*")
public class VisitorRecordController {
    @Autowired
    private VisitorRecordService visitorRecordService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping
    public Result<VisitorRecord> create(@RequestBody VisitorRecord record, @RequestHeader("Authorization") String authHeader) {
        try {
            Long userId = getUserIdFromToken(authHeader);
            VisitorRecord created = visitorRecordService.create(record, userId);
            return Result.success(created);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public Result<VisitorRecord> update(@PathVariable Long id, @RequestBody VisitorRecord record) {
        try {
            VisitorRecord updated = visitorRecordService.update(id, record);
            return Result.success(updated);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/{id}/checkout")
    public Result<VisitorRecord> checkOut(@PathVariable Long id) {
        try {
            VisitorRecord record = visitorRecordService.checkOut(id);
            return Result.success(record);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        try {
            visitorRecordService.delete(id);
            return Result.success(null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public Result<VisitorRecord> getById(@PathVariable Long id) {
        try {
            VisitorRecord record = visitorRecordService.getById(id);
            return Result.success(record);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping
    public Result<List<VisitorRecord>> getAll() {
        try {
            List<VisitorRecord> records = visitorRecordService.getAll();
            return Result.success(records);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/search")
    public Result<List<VisitorRecord>> search(
            @RequestParam(required = false) String visitorName,
            @RequestParam(required = false) String visitedPerson,
            @RequestParam(required = false) String status) {
        try {
            List<VisitorRecord> records = visitorRecordService.search(visitorName, visitedPerson, status);
            return Result.success(records);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    private Long getUserIdFromToken(String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        return jwtUtil.getUserIdFromToken(token);
    }
}
