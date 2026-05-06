package com.example.reimbursement.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ReimbursementApplication {
    private Long id;
    private String applicationNo;
    private Long userId;
    private Long overtimeRecordId;
    private String taxiCompany;
    private String taxiNo;
    private String startLocation;
    private String endLocation;
    private LocalDateTime travelTime;
    private BigDecimal amount;
    private String receiptUrls;
    private String remark;
    private String status;
    private String currentStep;
    private Long departmentApproverId;
    private LocalDateTime departmentApprovalTime;
    private String departmentRejectionReason;
    private Long financeApproverId;
    private LocalDateTime financeApprovalTime;
    private String financeRejectionReason;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
