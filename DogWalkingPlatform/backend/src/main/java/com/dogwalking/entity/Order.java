package com.dogwalking.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Order {
    private Long id;
    private Long publisherId;
    private Long takerId;
    private Long petId;
    private String title;
    private String description;
    private String address;
    private BigDecimal longitude;
    private BigDecimal latitude;
    private LocalDate serviceDate;
    private String startTime;
    private Integer duration;
    private BigDecimal reward;
    private String status;
    private String publisherRemark;
    private String takerRemark;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // 关联信息
    private String publisherNickname;
    private String publisherAvatar;
    private String takerNickname;
    private String takerAvatar;
    private String petName;
    private String petType;
    private String petBreed;
    private String petAvatar;
}