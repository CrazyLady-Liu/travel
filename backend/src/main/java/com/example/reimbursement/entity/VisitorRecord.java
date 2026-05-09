package com.example.reimbursement.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class VisitorRecord {
    private Long id;
    private String visitorName;
    private String visitorPhone;
    private String visitorIdCard;
    private String visitorCompany;
    private String visitedPerson;
    private String visitedDepartment;
    private String visitReason;
    private LocalDateTime visitTime;
    private LocalDateTime leaveTime;
    private String status;
    private String remark;
    private Long createdBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
