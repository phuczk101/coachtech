package com.poly.coachtech.service;

import com.poly.coachtech.dto.PtCreateRequest;
import com.poly.coachtech.dto.UserResponse;
import com.poly.coachtech.dto.UserUpdateRequest;

import java.util.List;

/**
 * UC-20: Nghiệp vụ quản lý người dùng dành cho Admin.
 */
public interface AdminUserService {

    /** Danh sách người dùng, lọc theo keyword / role / status (tham số có thể null). */
    List<UserResponse> findUsers(String keyword, String role, String status);

    UserResponse findByEmail(String email);

    /** Tạo tài khoản PT (chỉ Admin dùng chức năng này). */
    UserResponse createPt(PtCreateRequest request);

    UserResponse updateUser(String email, UserUpdateRequest request);

    /** Khóa (LOCKED) hoặc mở khóa (ACTIVE) tài khoản. */
    UserResponse updateStatus(String email, String status);

    void deleteUser(String email);
}
