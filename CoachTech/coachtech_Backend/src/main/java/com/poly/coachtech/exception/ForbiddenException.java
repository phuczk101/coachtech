package com.poly.coachtech.exception;

/** Lỗi 403: đã đăng nhập nhưng không đủ quyền / tài khoản bị khóa. */
public class ForbiddenException extends RuntimeException {
    public ForbiddenException(String message) {
        super(message);
    }
}
