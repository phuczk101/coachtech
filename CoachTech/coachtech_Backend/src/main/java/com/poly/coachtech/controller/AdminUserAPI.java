package com.poly.coachtech.controller;

import com.poly.coachtech.dto.ApiResponse;
import com.poly.coachtech.dto.PtCreateRequest;
import com.poly.coachtech.dto.UserResponse;
import com.poly.coachtech.dto.UserStatusRequest;
import com.poly.coachtech.dto.UserUpdateRequest;
import com.poly.coachtech.service.AdminUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * UC-20: Quản lý người dùng Client/PT dành cho Admin.
 */
@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
@Validated
public class AdminUserAPI {

    private final AdminUserService adminUserService;

    /** Danh sách + lọc theo keyword / role / status. */
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> findAll(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String role,
            @RequestParam(required = false) String status) {
        return ResponseEntity.ok(ApiResponse.ok("Lấy danh sách người dùng thành công",
                adminUserService.findUsers(keyword, role, status)));
    }

    @GetMapping("/{email}")
    public ResponseEntity<ApiResponse<UserResponse>> findOne(@PathVariable String email) {
        return ResponseEntity.ok(ApiResponse.ok("Lấy thông tin người dùng thành công",
                adminUserService.findByEmail(email)));
    }

    /** Tạo tài khoản PT - chỉ Admin sử dụng. */
    @PostMapping("/pt")
    public ResponseEntity<ApiResponse<UserResponse>> createPt(
            @RequestBody @Validated PtCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Tạo tài khoản PT thành công",
                        adminUserService.createPt(request)));
    }

    @PutMapping("/{email}")
    public ResponseEntity<ApiResponse<UserResponse>> update(
            @PathVariable String email,
            @RequestBody UserUpdateRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Cập nhật người dùng thành công",
                adminUserService.updateUser(email, request)));
    }

    /** Khóa / Mở khóa tài khoản: body {"status": "LOCKED"} hoặc {"status": "ACTIVE"}. */
    @PatchMapping("/{email}/status")
    public ResponseEntity<ApiResponse<UserResponse>> updateStatus(
            @PathVariable String email,
            @RequestBody @Validated UserStatusRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Cập nhật trạng thái thành công",
                adminUserService.updateStatus(email, request.getStatus())));
    }

    @DeleteMapping("/{email}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable String email) {
        adminUserService.deleteUser(email);
        return ResponseEntity.ok(ApiResponse.ok());
    }
}
