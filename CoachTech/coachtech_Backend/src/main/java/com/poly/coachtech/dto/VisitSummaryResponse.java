package com.poly.coachtech.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * UC-21: Tổng lượt truy cập nhanh cho dashboard.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VisitSummaryResponse {
    private long today;
    private long week;
    private long month;
    private long year;
}
