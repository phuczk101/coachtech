package com.poly.coachtech.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * UC-21: Kết quả thống kê lượt truy cập theo một mốc thời gian.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StatisticsResponse {

    private String range;          // day / week / month / year
    private long total;            // tổng lượt truy cập trong kỳ
    private long loggedInCount;    // số lượt của người dùng đã đăng nhập
    private long guestCount;       // số lượt của khách
    private List<StatItem> items;  // từng cột mốc thời gian con

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class StatItem {
        private String label;       // ví dụ "08h", "T2", "05/12", "T12"
        private long count;         // tổng lượt
        private long loggedInCount; // đăng nhập
        private long guestCount;    // khách
    }
}
