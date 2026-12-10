package com.poly.coachtech.controller;

import com.poly.coachtech.dto.ApiResponse;
import com.poly.coachtech.dto.AuthResponse;
import com.poly.coachtech.dto.ChangePasswordRequest;
import com.poly.coachtech.dto.ForgotPasswordRequest;
import com.poly.coachtech.dto.ResetPasswordRequest;
import com.poly.coachtech.dto.UserRegisterRequest;
import com.poly.coachtech.dto.UserLoginRequest;
import com.poly.coachtech.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Validated
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(@RequestBody @Validated UserRegisterRequest req) {
        AuthResponse res = authService.register(req.getEmail(), req.getPassword(), req.getFullName(), req.getPhone());
        return ResponseEntity.ok(ApiResponse.ok("Đăng ký thành công", res));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@RequestBody @Validated UserLoginRequest req) {
        AuthResponse res = authService.login(req.getEmail(), req.getPassword());
        return ResponseEntity.ok(ApiResponse.ok("Đăng nhập thành công", res));
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<ApiResponse<Void>> forgotPassword(@RequestBody @Validated ForgotPasswordRequest req) {
        authService.forgotPassword(req.getEmail());
        return ResponseEntity.ok(ApiResponse.ok());
    }

    @PostMapping("/reset-password")
    public ResponseEntity<ApiResponse<Void>> resetPassword(@RequestBody @Validated ResetPasswordRequest req) {
        authService.resetPassword(req.getEmail(), req.getToken(), req.getNewPassword());
        return ResponseEntity.ok(ApiResponse.ok());
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout() {
        authService.logout();
        return ResponseEntity.ok(ApiResponse.ok());
    }
}
