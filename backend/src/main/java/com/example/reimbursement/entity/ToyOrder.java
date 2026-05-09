package com.example.reimbursement.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ToyOrder {
    private Long id;
    private Long userId;
    private String orderNo;
    private String toyName;
    private String toyType;
    private String toyCondition;
    private Integer toyAge;
    private Integer quantity;
    private String description;
    private BigDecimal estimatedPrice;
    private BigDecimal finalPrice;
    private String status;
    private String pickupAddress;
    private LocalDateTime pickupTime;
    private String contactName;
    private String contactPhone;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
