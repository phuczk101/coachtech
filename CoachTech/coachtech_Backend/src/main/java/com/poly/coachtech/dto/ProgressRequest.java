package com.poly.coachtech.dto;

import lombok.Data;

/**
 * UC-13: Client cập nhật tiến độ trên một dòng lịch tập.
 */
@Data
public class ProgressRequest {
    private Boolean isCompleted;
    private String actualResult; // mức tạ / số lần lặp thực tế
    private String clientNote;
}
