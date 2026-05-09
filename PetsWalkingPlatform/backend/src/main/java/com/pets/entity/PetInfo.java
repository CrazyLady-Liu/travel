package com.pets.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PetInfo {
    private Long id;
    private Long ownerId;
    private String petName;
    private String petType;
    private String breed;
    private Integer age;
    private String gender;
    private BigDecimal weight;
    private String avatar;
    private String personality;
    private String specialNeeds;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
