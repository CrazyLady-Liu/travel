package com.example.reimbursement.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Doctor {
    private Long id;
    private String name;
    private Long departmentId;
    private String title;
    private String avatar;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String departmentName;
}
