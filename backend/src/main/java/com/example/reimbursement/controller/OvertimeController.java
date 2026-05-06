package com.example.reimbursement.controller;

import com.example.reimbursement.dto.Result;
import com.example.reimbursement.entity.OvertimeRecord;
import com.example.reimbursement.service.OvertimeService;
import com.example.reimbursement.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/overtime")
@RequiredArgsConstructor
public class OvertimeController {
    private final OvertimeService overtimeService;
    private final JwtUtil jwtUtil;

    @GetMapping("/list")
    public Result<Map<String, Object>> getOvertimeList(@RequestHeader("Authorization") String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        Long userId = jwtUtil.getUserIdFromToken(token);
        Result<List<OvertimeRecord>> result = overtimeService.getOvertimeList(userId);
        
        Map<String, Object> data = new HashMap<>();
        data.put("records", result.getData());
        data.put("total", result.getData().size());
        
        return Result.success(data);
    }

    @GetMapping("/approved")
    public Result<List<OvertimeRecord>> getApprovedOvertimeList(@RequestHeader("Authorization") String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        Long userId = jwtUtil.getUserIdFromToken(token);
        return overtimeService.getApprovedOvertimeList(userId);
    }

    @GetMapping("/{id}")
    public Result<OvertimeRecord> getOvertimeDetail(@PathVariable Long id) {
        return overtimeService.getOvertimeDetail(id);
    }

    @PostMapping("/create")
    public Result<OvertimeRecord> createOvertime(
            @RequestHeader("Authorization") String token,
            @RequestBody OvertimeRecord record) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        Long userId = jwtUtil.getUserIdFromToken(token);
        return overtimeService.createOvertime(record, userId);
    }
}
