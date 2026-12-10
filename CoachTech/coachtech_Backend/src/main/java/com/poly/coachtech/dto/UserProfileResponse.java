package com.poly.coachtech.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class UserProfileResponse {
    private String email;
    private String fullName;
    private String phone;
    private String avatarUrl;
    private String role;
    private String status;
    private String gender;
    private BigDecimal heightCm;
    private BigDecimal weightKg;
    private String goal;
    private String injuryHistory;
}
