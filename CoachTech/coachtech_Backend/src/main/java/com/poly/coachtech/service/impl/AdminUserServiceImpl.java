package com.poly.coachtech.service.impl;

import com.poly.coachtech.dto.PtCreateRequest;
import com.poly.coachtech.dto.UserResponse;
import com.poly.coachtech.dto.UserUpdateRequest;
import com.poly.coachtech.entity.User;
import com.poly.coachtech.repository.UserRepository;
import com.poly.coachtech.service.AdminUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AdminUserServiceImpl implements AdminUserService {

    private static final List<String> VALID_ROLES = List.of("CLIENT", "PT", "ADMIN");
    private static final List<String> VALID_STATUSES = List.of("ACTIVE", "LOCKED");

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> findUsers(String keyword, String role, String status) {
        String kw = keyword == null ? "" : keyword.trim().toLowerCase();

        return userRepository.findAll().stream()
                .filter(u -> kw.isEmpty()
                        || u.getEmail().toLowerCase().contains(kw)
                        || (u.getFullName() != null && u.getFullName().toLowerCase().contains(kw)))
                .filter(u -> role == null || role.isBlank() || role.equalsIgnoreCase(u.getRole()))
                .filter(u -> status == null || status.isBlank() || status.equalsIgnoreCase(u.getStatus()))
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse findByEmail(String email) {
        return toResponse(getUser(email));
    }

    @Override
    public UserResponse createPt(PtCreateRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email đã tồn tại: " + request.getEmail());
        }

        User pt = User.builder()
                .email(request.getEmail())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .fullName(request.getFullName())
                .phone(request.getPhone())
                .role("PT")       // luôn là PT, không nhận role từ client
                .status("ACTIVE")
                .build();

        return toResponse(userRepository.save(pt));
    }

    @Override
    public UserResponse updateUser(String email, UserUpdateRequest request) {
        User user = getUser(email);

        if (request.getRole() != null) {
            String role = request.getRole().toUpperCase();
            if (!VALID_ROLES.contains(role)) {
                throw new RuntimeException("Vai trò không hợp lệ: " + request.getRole());
            }
            user.setRole(role);
        }
        if (request.getStatus() != null) {
            user.setStatus(validateStatus(request.getStatus()));
        }
        if (request.getFullName() != null) user.setFullName(request.getFullName());
        if (request.getPhone() != null) user.setPhone(request.getPhone());
        if (request.getAvatarUrl() != null) user.setAvatarUrl(request.getAvatarUrl());

        return toResponse(userRepository.save(user));
    }

    @Override
    public UserResponse updateStatus(String email, String status) {
        User user = getUser(email);
        user.setStatus(validateStatus(status));
        return toResponse(userRepository.save(user));
    }

    @Override
    public void deleteUser(String email) {
        User user = getUser(email);
        try {
            userRepository.delete(user);
        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException("Không thể xóa: người dùng đang được tham chiếu bởi dữ liệu khác");
        }
    }

    // ================= Helpers =================

    private User getUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng với email: " + email));
    }

    private String validateStatus(String status) {
        String s = status == null ? "" : status.toUpperCase();
        if (!VALID_STATUSES.contains(s)) {
            throw new RuntimeException("Trạng thái không hợp lệ (chỉ ACTIVE hoặc LOCKED)");
        }
        return s;
    }

    private UserResponse toResponse(User u) {
        return UserResponse.builder()
                .email(u.getEmail())
                .fullName(u.getFullName())
                .phone(u.getPhone())
                .avatarUrl(u.getAvatarUrl())
                .role(u.getRole())
                .status(u.getStatus())
                .build();
    }
}
