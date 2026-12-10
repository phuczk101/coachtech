package com.poly.coachtech.service;

import com.poly.coachtech.dto.AuthResponse;

public interface AuthService {
    AuthResponse register(String email, String password, String fullName, String phone);
    AuthResponse login(String email, String password);
    void forgotPassword(String email);
    void resetPassword(String email, String token, String newPassword);
    void logout();
}
