package com.poly.coachtech.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * UC-20: Khóa / Mở khóa tài khoản.
 */
@Data
public class UserStatusRequest {

    @NotBlank(message = "Trạng thái không được để trống")
    private String status; // ACTIVE hoặc LOCKED
}
