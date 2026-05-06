package com.example.reimbursement.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class User {
    private Long id;
    private String employeeNo;
    private String name;
    private String phone;
    private String password;
    private String department;
    private String position;
    private String role;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
