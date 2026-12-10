package com.poly.coachtech.controller;

import com.poly.coachtech.dto.ApiResponse;
import com.poly.coachtech.dto.StatisticsResponse;
import com.poly.coachtech.dto.VisitSummaryResponse;
import com.poly.coachtech.service.AdminStatsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * UC-21: Thống kê lượt truy cập (Admin).
 */
@RestController
@RequestMapping("/api/admin/statistics")
@RequiredArgsConstructor
public class AdminStatsAPI {

    private final AdminStatsService adminStatsService;

    /**
     * Thống kê theo mốc thời gian.
     * Ví dụ: GET /api/admin/statistics?range=day|week|month|year
     */
    @GetMapping
    public ResponseEntity<ApiResponse<StatisticsResponse>> getStatistics(
            @RequestParam(defaultValue = "day") String range) {
        return ResponseEntity.ok(ApiResponse.ok("Lấy thống kê thành công",
                adminStatsService.getStatistics(range)));
    }

    /** Tổng lượt truy cập nhanh: hôm nay / tuần / tháng / năm. */
    @GetMapping("/summary")
    public ResponseEntity<ApiResponse<VisitSummaryResponse>> getSummary() {
        return ResponseEntity.ok(ApiResponse.ok("Lấy tổng quan truy cập thành công",
                adminStatsService.getSummary()));
    }
}
