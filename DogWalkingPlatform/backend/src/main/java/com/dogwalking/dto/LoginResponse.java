package com.dogwalking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {
    private String token;
    private UserDTO user;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserDTO {
        private Long id;
        private String phone;
        private String nickname;
        private String avatar;
        private String gender;
        private String address;
        private String bio;
        private Double rating;
        private Integer totalOrders;
    }
}