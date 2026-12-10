package com.poly.coachtech.exception;

import com.poly.coachtech.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Bắt exception toàn cục và trả về JSON thống nhất { success, message, data }.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Lỗi validation DTO (ví dụ: mật khẩu < 6 ký tự, email sai định dạng...).
     * Trả về message tiếng Việt đầu tiên để frontend dễ hiển thị.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidation(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(FieldError::getDefaultMessage)
                .orElse("Dữ liệu không hợp lệ");

        return ResponseEntity
                .badRequest()
                .body(ApiResponse.error(message));
    }

    /**
     * Lỗi nghiệp vụ ném ra từ Service (email tồn tại, sai mật khẩu, tài khoản khóa...).
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse<Void>> handleRuntime(RuntimeException ex) {
        return ResponseEntity
                .badRequest()
                .body(ApiResponse.error(ex.getMessage()));
    }
}
