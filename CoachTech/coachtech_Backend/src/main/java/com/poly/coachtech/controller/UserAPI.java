package com.poly.coachtech.controller;

import com.poly.coachtech.dto.ApiResponse;
import com.poly.coachtech.dto.ChangePasswordRequest;
import com.poly.coachtech.dto.UserProfileRequest;
import com.poly.coachtech.dto.UserProfileResponse;
import com.poly.coachtech.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * UC-04/05/06: hồ sơ & mật khẩu của chính người dùng đang đăng nhập.
 * Email lấy từ JWT (Authentication), không tin tham số client gửi.
 */
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Validated
public class UserAPI {

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserProfileResponse>> getProfile(Authentication auth) {
        return ResponseEntity.ok(ApiResponse.ok("Lấy hồ sơ thành công",
                userService.getProfile(auth.getName())));
    }

    @PutMapping("/me")
    public ResponseEntity<ApiResponse<UserProfileResponse>> updateProfile(
            Authentication auth,
            @RequestBody @Validated UserProfileRequest req) {
        return ResponseEntity.ok(ApiResponse.ok("Cập nhật hồ sơ thành công",
                userService.updateProfile(auth.getName(), req)));
    }

    @PostMapping("/change-password")
    public ResponseEntity<ApiResponse<Void>> changePassword(
            Authentication auth,
            @RequestBody @Validated ChangePasswordRequest req) {
        userService.changePassword(auth.getName(), req.getCurrentPassword(), req.getNewPassword());
        return ResponseEntity.ok(ApiResponse.ok());
    }
}
