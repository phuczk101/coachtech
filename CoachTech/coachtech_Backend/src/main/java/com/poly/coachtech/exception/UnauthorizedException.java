package com.poly.coachtech.exception;

/** Lỗi 401: chưa đăng nhập hoặc sai thông tin đăng nhập. */
public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String message) {
        super(message);
    }
}
