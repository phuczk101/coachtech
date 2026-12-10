package com.poly.coachtech.service;

import com.poly.coachtech.dto.UserProfileRequest;
import com.poly.coachtech.dto.UserProfileResponse;

public interface UserService {
    UserProfileResponse getProfile(String email);
    UserProfileResponse updateProfile(String email, UserProfileRequest request);
    void changePassword(String email, String currentPassword, String newPassword);
}
