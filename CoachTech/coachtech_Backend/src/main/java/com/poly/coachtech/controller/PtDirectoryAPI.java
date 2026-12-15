package com.poly.coachtech.controller;

import com.poly.coachtech.dto.ApiResponse;
import com.poly.coachtech.dto.UserResponse;
import com.poly.coachtech.service.AdminUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * UC-11: Danh sách PT đang hoạt động để Client chọn và gửi yêu cầu.
 */
@RestController
@RequiredArgsConstructor
public class PtDirectoryAPI {

    private final AdminUserService adminUserService;

    @GetMapping("/api/pts")
    public ResponseEntity<ApiResponse<List<UserResponse>>> findAllPts() {
        return ResponseEntity.ok(ApiResponse.ok("Lấy danh sách PT thành công",
                adminUserService.findUsers(null, "PT", "ACTIVE")));
    }
}
