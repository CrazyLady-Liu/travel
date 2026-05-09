package com.dogwalking.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Review {
    private Long id;
    private Long orderId;
    private Long reviewerId;
    private Long reviewedUserId;
    private Integer rating;
    private String comment;
    private LocalDateTime createdAt;
    
    // 关联信息
    private String reviewerNickname;
    private String reviewerAvatar;
}