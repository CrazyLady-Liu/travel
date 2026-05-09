package com.pets.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PetUser {
    private Long id;
    private String phone;
    private String password;
    private String nickname;
    private String avatar;
    private String gender;
    private String address;
    private String bio;
    private BigDecimal rating;
    private Integer orderCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
