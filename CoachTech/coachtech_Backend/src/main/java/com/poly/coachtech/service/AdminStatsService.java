package com.poly.coachtech.service;

import com.poly.coachtech.dto.StatisticsResponse;
import com.poly.coachtech.dto.VisitSummaryResponse;

/**
 * UC-21: Nghiệp vụ thống kê lượt truy cập.
 */
public interface AdminStatsService {

    /**
     * Thống kê theo mốc thời gian.
     * @param range "day" | "week" | "month" | "year"
     */
    StatisticsResponse getStatistics(String range);

    /** Tổng lượt truy cập của hôm nay / tuần này / tháng này / năm nay. */
    VisitSummaryResponse getSummary();
}
