package com.poly.coachtech.dto;

import lombok.Data;

/**
 * UC-15: PT cập nhật ghi chú / trạng thái học viên.
 */
@Data
public class PtClientUpdateRequest {
    private String ptNotes;
    private String status; // ACTIVE / COMPLETED / CANCELLED
}
