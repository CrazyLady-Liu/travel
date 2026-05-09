package com.pets.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class PetOrder {
    private Long id;
    private Long publisherId;
    private Long takerId;
    private Long petId;
    private String orderTitle;
    private String description;
    private String serviceAddress;
    private LocalDate serviceDate;
    private String startTime;
    private Integer duration;
    private BigDecimal reward;
    private String orderStatus;
    private String publishRemark;
    private String takeRemark;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private String publisherNickname;
    private String publisherAvatar;
    private String takerNickname;
    private String takerAvatar;
    private String petName;
    private String petType;
    private String petBreed;
    private String petAvatar;
}
