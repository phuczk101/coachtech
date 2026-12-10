package com.poly.coachtech.dto;

import jakarta.validation.constraints.Email;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class UserProfileRequest {
    private String fullName;
    private String phone;
    private String avatarUrl;
    private String gender;
    private BigDecimal heightCm;
    private BigDecimal weightKg;
    private String goal;
    private String injuryHistory;

    @Email(message = "Email không hợp lệ")
    private String email;
}
