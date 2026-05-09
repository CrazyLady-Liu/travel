package com.example.reimbursement.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PropertyUser {
    private Long id;
    private String username;
    private String password;
    private String name;
    private String phone;
    private String role;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
