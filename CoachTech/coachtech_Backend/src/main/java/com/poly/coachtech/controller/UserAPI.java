package com.poly.coachtech.controller;

import com.poly.coachtech.dto.ApiResponse;
import com.poly.coachtech.dto.ChangePasswordRequest;
import com.poly.coachtech.dto.UserProfileRequest;
import com.poly.coachtech.dto.UserProfileResponse;
import com.poly.coachtech.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Validated
public class UserAPI {

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserProfileResponse>> getProfile(@RequestParam String email) {
        UserProfileResponse profile = userService.getProfile(email);
        return ResponseEntity.ok(ApiResponse.ok("Lấy hồ sơ thành công", profile));
    }

    @PutMapping("/me")
    public ResponseEntity<ApiResponse<UserProfileResponse>> updateProfile(
            @RequestParam String email,
            @RequestBody @Validated UserProfileRequest req) {
        UserProfileResponse profile = userService.updateProfile(email, req);
        return ResponseEntity.ok(ApiResponse.ok("Cập nhật hồ sơ thành công", profile));
    }

    @PostMapping("/change-password")
    public ResponseEntity<ApiResponse<Void>> changePassword(
            @RequestParam String email,
            @RequestBody @Validated ChangePasswordRequest req) {
        userService.changePassword(email, req.getCurrentPassword(), req.getNewPassword());
        return ResponseEntity.ok(ApiResponse.ok());
    }
}
