package com.poly.coachtech.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * UC-15: Thông tin học viên kèm hồ sơ chỉ số để PT quản lý.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PtClientResponse {
    private Long id;
    private String ptEmail;
    private String clientEmail;
    private String clientFullName;
    private String phone;
    private String gender;
    private BigDecimal heightCm;
    private BigDecimal weightKg;
    private String goal;
    private String injuryHistory;
    private String ptNotes;
    private String status;
    private Long requestId;
}
