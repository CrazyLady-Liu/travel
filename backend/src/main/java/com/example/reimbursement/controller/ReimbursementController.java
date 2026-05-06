package com.example.reimbursement.controller;

import com.example.reimbursement.dto.Result;
import com.example.reimbursement.entity.ReimbursementApplication;
import com.example.reimbursement.service.ReimbursementService;
import com.example.reimbursement.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reimbursement")
@RequiredArgsConstructor
public class ReimbursementController {
    private final ReimbursementService reimbursementService;
    private final JwtUtil jwtUtil;

    @GetMapping("/list")
    public Result<Map<String, Object>> getReimbursementList(@RequestHeader("Authorization") String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        Long userId = jwtUtil.getUserIdFromToken(token);
        Result<List<ReimbursementApplication>> result = reimbursementService.getReimbursementList(userId);
        
        Map<String, Object> data = new HashMap<>();
        data.put("records", result.getData());
        data.put("total", result.getData().size());
        
        return Result.success(data);
    }

    @GetMapping("/{id}")
    public Result<ReimbursementApplication> getReimbursementDetail(@PathVariable Long id) {
        return reimbursementService.getReimbursementDetail(id);
    }

    @PostMapping("/create")
    public Result<ReimbursementApplication> createReimbursement(
            @RequestHeader("Authorization") String token,
            @RequestBody ReimbursementApplication application) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        Long userId = jwtUtil.getUserIdFromToken(token);
        return reimbursementService.createReimbursement(application, userId);
    }

    @PostMapping("/{id}/upload")
    public Result<String> uploadReceipt(
            @RequestHeader("Authorization") String token,
            @PathVariable Long id,
            @RequestParam("files") List<MultipartFile> files) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        Long userId = jwtUtil.getUserIdFromToken(token);
        return reimbursementService.uploadReceipt(id, files, userId);
    }

    @PostMapping("/{id}/cancel")
    public Result<String> cancelReimbursement(
            @RequestHeader("Authorization") String token,
            @PathVariable Long id) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        Long userId = jwtUtil.getUserIdFromToken(token);
        return reimbursementService.cancelReimbursement(id, userId);
    }
}
