package com.poly.coachtech.controller;

import com.poly.coachtech.dto.ApiResponse;
import com.poly.coachtech.dto.FeedbackRequest;
import com.poly.coachtech.dto.ProgressRequest;
import com.poly.coachtech.entity.WorkoutPlan;
import com.poly.coachtech.entity.WorkoutPlanItem;
import com.poly.coachtech.security.AccessGuard;
import com.poly.coachtech.service.WorkoutPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * UC-09/12/13/16/18: Lịch tập.
 * "actorEmail" luôn lấy từ JWT, không nhận từ query param.
 */
@RestController
@RequestMapping("/api/workout-plans")
@RequiredArgsConstructor
public class WorkoutPlanAPI {

    private final WorkoutPlanService service;
    private final AccessGuard accessGuard;

    private String roleOf(Authentication auth) {
        return auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(a -> a.startsWith("ROLE_"))
                .map(a -> a.substring(5))
                .findFirst().orElse("CLIENT");
    }

    /** Tất cả lịch (cá nhân + PT giao) của một client (chính chủ, Admin hoặc PT quản lý). */
    @GetMapping("/owner/{email}")
    public ResponseEntity<ApiResponse<List<WorkoutPlan>>> findByOwner(@PathVariable String email,
                                                                      Authentication auth) {
        accessGuard.requireSelfAdminOrManaged(email, auth.getName(), roleOf(auth));
        return ResponseEntity.ok(ApiResponse.ok("Lấy lịch tập thành công", service.findByOwner(email)));
    }

    /** Các lịch do một PT tạo/giao (chính PT hoặc Admin). */
    @GetMapping("/creator/{email}")
    public ResponseEntity<ApiResponse<List<WorkoutPlan>>> findByCreator(@PathVariable String email,
                                                                        Authentication auth) {
        accessGuard.requireSelfOrAdmin(email, auth.getName(), roleOf(auth));
        return ResponseEntity.ok(ApiResponse.ok("Lấy lịch tập thành công", service.findByCreator(email)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<WorkoutPlan>> findById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("Lấy chi tiết lịch tập thành công", service.findById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<WorkoutPlan>> create(Authentication auth,
                                                           @RequestBody WorkoutPlan plan) {
        plan.setCreatedByEmail(auth.getName());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Tạo lịch tập thành công", service.create(plan)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<WorkoutPlan>> update(@PathVariable Long id,
                                                           Authentication auth,
                                                           @RequestBody WorkoutPlan dto) {
        return ResponseEntity.ok(ApiResponse.ok("Cập nhật lịch tập thành công",
                service.update(id, auth.getName(), dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id, Authentication auth) {
        service.delete(id, auth.getName());
        return ResponseEntity.ok(ApiResponse.ok());
    }

    // ================= Dòng bài tập =================

    @PostMapping("/{planId}/items")
    public ResponseEntity<ApiResponse<WorkoutPlanItem>> addItem(@PathVariable Long planId,
                                                                Authentication auth,
                                                                @RequestBody WorkoutPlanItem item) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Thêm bài tập thành công",
                        service.addItem(planId, auth.getName(), item)));
    }

    @PutMapping("/items/{itemId}")
    public ResponseEntity<ApiResponse<WorkoutPlanItem>> updateItem(@PathVariable Long itemId,
                                                                   Authentication auth,
                                                                   @RequestBody WorkoutPlanItem dto) {
        return ResponseEntity.ok(ApiResponse.ok("Cập nhật bài tập thành công",
                service.updateItem(itemId, auth.getName(), dto)));
    }

    @DeleteMapping("/items/{itemId}")
    public ResponseEntity<ApiResponse<Void>> deleteItem(@PathVariable Long itemId, Authentication auth) {
        service.deleteItem(itemId, auth.getName());
        return ResponseEntity.ok(ApiResponse.ok());
    }

    /** UC-13: client cập nhật tiến độ (không sửa được cấu trúc lịch PT giao). */
    @PatchMapping("/items/{itemId}/progress")
    public ResponseEntity<ApiResponse<WorkoutPlanItem>> updateProgress(@PathVariable Long itemId,
                                                                       Authentication auth,
                                                                       @RequestBody ProgressRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Cập nhật tiến độ thành công",
                service.updateProgress(itemId, auth.getName(), request)));
    }

    /** UC-18: PT ghi feedback cho dòng lịch tập. */
    @PatchMapping("/items/{itemId}/feedback")
    public ResponseEntity<ApiResponse<WorkoutPlanItem>> updateFeedback(@PathVariable Long itemId,
                                                                       Authentication auth,
                                                                       @RequestBody FeedbackRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Gửi feedback thành công",
                service.updateFeedback(itemId, auth.getName(), request.getPtFeedback())));
    }
}
