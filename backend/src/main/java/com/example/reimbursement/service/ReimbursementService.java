package com.example.reimbursement.service;

import com.example.reimbursement.dto.Result;
import com.example.reimbursement.entity.OvertimeRecord;
import com.example.reimbursement.entity.ReimbursementApplication;
import com.example.reimbursement.mapper.OvertimeRecordMapper;
import com.example.reimbursement.mapper.ReimbursementApplicationMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ReimbursementService {
    private final ReimbursementApplicationMapper reimbursementApplicationMapper;
    private final OvertimeRecordMapper overtimeRecordMapper;

    @Value("${file.upload-path}")
    private String uploadPath;

    public Result<List<ReimbursementApplication>> getReimbursementList(Long userId) {
        List<ReimbursementApplication> applications = reimbursementApplicationMapper.selectByUserId(userId);
        return Result.success(applications);
    }

    public Result<ReimbursementApplication> getReimbursementDetail(Long id) {
        ReimbursementApplication application = reimbursementApplicationMapper.selectById(id);
        if (application == null) {
            return Result.error("申请不存在");
        }
        return Result.success(application);
    }

    public Result<ReimbursementApplication> createReimbursement(ReimbursementApplication application, Long userId) {
        OvertimeRecord overtimeRecord = overtimeRecordMapper.selectById(application.getOvertimeRecordId());
        if (overtimeRecord == null || !overtimeRecord.getStatus().equals("APPROVED")) {
            return Result.error("只能关联已审核通过的加班记录");
        }

        application.setUserId(userId);
        application.setApplicationNo(generateApplicationNo());
        application.setStatus("PENDING");
        application.setCurrentStep("DEPARTMENT");

        reimbursementApplicationMapper.insert(application);
        return Result.success("报销申请创建成功", application);
    }

    public Result<String> uploadReceipt(Long applicationId, List<MultipartFile> files, Long userId) {
        ReimbursementApplication application = reimbursementApplicationMapper.selectById(applicationId);
        if (application == null || !application.getUserId().equals(userId)) {
            return Result.error("无权操作");
        }

        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        List<String> urls = new ArrayList<>();
        for (MultipartFile file : files) {
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String filename = UUID.randomUUID().toString() + extension;
            File destFile = new File(uploadPath + filename);
            try {
                file.transferTo(destFile);
                urls.add("/uploads/receipts/" + filename);
            } catch (IOException e) {
                return Result.error("文件上传失败");
            }
        }

        String existingUrls = application.getReceiptUrls();
        String newUrls = existingUrls != null ? existingUrls + "," + String.join(",", urls) : String.join(",", urls);
        reimbursementApplicationMapper.updateReceiptUrls(applicationId, newUrls);

        return Result.success("文件上传成功", String.join(",", urls));
    }

    public Result<String> cancelReimbursement(Long id, Long userId) {
        ReimbursementApplication application = reimbursementApplicationMapper.selectById(id);
        if (application == null || !application.getUserId().equals(userId)) {
            return Result.error("无权操作");
        }
        if (!application.getStatus().equals("PENDING")) {
            return Result.error("只有待审批的申请可以撤销");
        }

        reimbursementApplicationMapper.updateStatus(id, "CANCELLED");
        return Result.success("撤销成功");
    }

    private String generateApplicationNo() {
        return "BX" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) +
                String.format("%04d", (int) (Math.random() * 10000));
    }
}
