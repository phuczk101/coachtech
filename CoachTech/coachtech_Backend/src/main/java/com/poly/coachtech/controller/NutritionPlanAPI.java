package com.poly.coachtech.controller;

import com.poly.coachtech.dto.ApiResponse;
import com.poly.coachtech.dto.FeedbackRequest;
import com.poly.coachtech.entity.NutritionPlan;
import com.poly.coachtech.security.AccessGuard;
import com.poly.coachtech.service.NutritionPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * UC-10/12/17/18: Kế hoạch dinh dưỡng. Actor lấy từ JWT.
 */
@RestController
@RequestMapping("/api/nutrition-plans")
@RequiredArgsConstructor
public class NutritionPlanAPI {

    private final NutritionPlanService service;
    private final AccessGuard accessGuard;

    private String roleOf(Authentication auth) {
        return auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(a -> a.startsWith("ROLE_"))
                .map(a -> a.substring(5))
                .findFirst().orElse("CLIENT");
    }

    @GetMapping("/owner/{email}")
    public ResponseEntity<ApiResponse<List<NutritionPlan>>> findByOwner(@PathVariable String email,
                                                                        Authentication auth) {
        accessGuard.requireSelfAdminOrManaged(email, auth.getName(), roleOf(auth));
        return ResponseEntity.ok(ApiResponse.ok("Lấy kế hoạch dinh dưỡng thành công", service.findByOwner(email)));
    }

    @GetMapping("/creator/{email}")
    public ResponseEntity<ApiResponse<List<NutritionPlan>>> findByCreator(@PathVariable String email,
                                                                          Authentication auth) {
        accessGuard.requireSelfOrAdmin(email, auth.getName(), roleOf(auth));
        return ResponseEntity.ok(ApiResponse.ok("Lấy kế hoạch dinh dưỡng thành công", service.findByCreator(email)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<NutritionPlan>> findById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("Lấy chi tiết kế hoạch thành công", service.findById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<NutritionPlan>> create(Authentication auth,
                                                             @RequestBody NutritionPlan plan) {
        plan.setCreatedByEmail(auth.getName());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Tạo kế hoạch dinh dưỡng thành công", service.create(plan)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<NutritionPlan>> update(@PathVariable Long id,
                                                             Authentication auth,
                                                             @RequestBody NutritionPlan dto) {
        return ResponseEntity.ok(ApiResponse.ok("Cập nhật kế hoạch thành công",
                service.update(id, auth.getName(), dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id, Authentication auth) {
        service.delete(id, auth.getName());
        return ResponseEntity.ok(ApiResponse.ok());
    }

    /** UC-18: PT ghi feedback cho kế hoạch dinh dưỡng. */
    @PatchMapping("/{id}/feedback")
    public ResponseEntity<ApiResponse<NutritionPlan>> updateFeedback(@PathVariable Long id,
                                                                     Authentication auth,
                                                                     @RequestBody FeedbackRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Gửi feedback thành công",
                service.updateFeedback(id, auth.getName(), request.getPtFeedback())));
    }
}
