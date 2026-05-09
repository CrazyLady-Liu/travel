package com.example.reimbursement.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Order {
    private Long id;
    private Long publisherId;
    private Long takerId;
    private String petName;
    private String petType;
    private Integer petAge;
    private String petGender;
    private String petBreed;
    private BigDecimal petWeight;
    private String address;
    private LocalDate walkDate;
    private String walkTime;
    private Integer duration;
    private BigDecimal reward;
    private String remark;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    private String publisherNickname;
    private String takerNickname;
}
