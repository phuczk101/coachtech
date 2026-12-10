package com.poly.coachtech.dto;

import lombok.Data;

/**
 * UC-20: Admin cập nhật thông tin người dùng (các trường null sẽ được bỏ qua).
 */
@Data
public class UserUpdateRequest {
    private String fullName;
    private String phone;
    private String avatarUrl;
    private String role;   // CLIENT / PT / ADMIN
    private String status; // ACTIVE / LOCKED
}
