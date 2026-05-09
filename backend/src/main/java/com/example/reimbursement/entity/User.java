package com.example.reimbursement.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class User {
    private Long id;
    private String phone;
    private String password;
    private String name;
    private String idCard;
    private String role;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
