package com.dogwalking.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Pet {
    private Long id;
    private Long ownerId;
    private String name;
    private String type;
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