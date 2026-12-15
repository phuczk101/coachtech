package com.poly.coachtech.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * UC-14: PT duyệt / từ chối yêu cầu.
 */
@Data
public class RequestStatusUpdate {

    @NotBlank(message = "Trạng thái không được để trống")
    private String status; // APPROVED / REJECTED
}
