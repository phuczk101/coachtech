package com.poly.coachtech.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * UC-11: Client gửi yêu cầu tham gia khóa học cho PT.
 */
@Data
public class CourseRequestCreate {

    @NotBlank(message = "Email client không được để trống")
    @Email(message = "Email client không hợp lệ")
    private String clientEmail;

    @NotBlank(message = "Email PT không được để trống")
    @Email(message = "Email PT không hợp lệ")
    private String ptEmail;

    private String message;
}
