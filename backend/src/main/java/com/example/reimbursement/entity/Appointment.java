package com.example.reimbursement.entity;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Appointment {
    private Long id;
    private Long userId;
    private Long doctorId;
    private Long departmentId;
    private Long scheduleId;
    private LocalDate appointmentDate;
    private String timeSlot;
    private String status;
    private String remark;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String userName;
    private String doctorName;
    private String departmentName;
}
