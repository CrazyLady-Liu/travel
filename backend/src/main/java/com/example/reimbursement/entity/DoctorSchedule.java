package com.example.reimbursement.entity;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class DoctorSchedule {
    private Long id;
    private Long doctorId;
    private LocalDate date;
    private String timeSlot;
    private Integer maxPatients;
    private Integer bookedCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String doctorName;
    private String departmentName;
}
