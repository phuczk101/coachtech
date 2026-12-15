package com.poly.coachtech.controller;

import com.poly.coachtech.dto.ApiResponse;
import com.poly.coachtech.dto.CourseRequestCreate;
import com.poly.coachtech.dto.RequestStatusUpdate;
import com.poly.coachtech.entity.CourseRequest;
import com.poly.coachtech.security.AccessGuard;
import com.poly.coachtech.service.CourseRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * UC-11: Client gửi yêu cầu. UC-14: PT xem & duyệt / từ chối.
 */
@RestController
@RequestMapping("/api/course-requests")
@RequiredArgsConstructor
@Validated
public class CourseRequestAPI {

    private final CourseRequestService service;
    private final AccessGuard accessGuard;

    private String roleOf(Authentication auth) {
        return auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(a -> a.startsWith("ROLE_"))
                .map(a -> a.substring(5))
                .findFirst().orElse("CLIENT");
    }

    /** UC-11: Client gửi yêu cầu - clientEmail luôn là chính người đăng nhập. */
    @PostMapping
    public ResponseEntity<ApiResponse<CourseRequest>> create(
            Authentication auth,
            @RequestBody @Validated CourseRequestCreate request) {
        request.setClientEmail(auth.getName());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Gửi yêu cầu thành công", service.create(request)));
    }

    @GetMapping("/client/{email}")
    public ResponseEntity<ApiResponse<List<CourseRequest>>> findByClient(@PathVariable String email,
                                                                         Authentication auth) {
        accessGuard.requireSelfOrAdmin(email, auth.getName(), roleOf(auth));
        return ResponseEntity.ok(ApiResponse.ok("Lấy yêu cầu thành công", service.findByClient(email)));
    }

    @GetMapping("/pt/{email}")
    public ResponseEntity<ApiResponse<List<CourseRequest>>> findByPt(
            @PathVariable String email,
            @RequestParam(required = false) String status,
            Authentication auth) {
        accessGuard.requireSelfOrAdmin(email, auth.getName(), roleOf(auth));
        return ResponseEntity.ok(ApiResponse.ok("Lấy yêu cầu thành công", service.findByPt(email, status)));
    }

    /** UC-14: chỉ PT nhận yêu cầu mới được duyệt / từ chối. */
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<CourseRequest>> updateStatus(
            @PathVariable Long id,
            Authentication auth,
            @RequestBody @Validated RequestStatusUpdate request) {
        return ResponseEntity.ok(ApiResponse.ok("Cập nhật yêu cầu thành công",
                service.updateStatus(id, request.getStatus(), auth.getName())));
    }
}
