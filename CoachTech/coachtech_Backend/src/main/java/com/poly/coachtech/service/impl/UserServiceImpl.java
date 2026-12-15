package com.poly.coachtech.service.impl;

import com.poly.coachtech.dto.UserProfileRequest;
import com.poly.coachtech.dto.UserProfileResponse;
import com.poly.coachtech.entity.ClientProfile;
import com.poly.coachtech.entity.User;
import com.poly.coachtech.repository.ClientProfileRepository;
import com.poly.coachtech.repository.UserRepository;
import com.poly.coachtech.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ClientProfileRepository clientProfileRepository;
    private final org.springframework.security.crypto.password.PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository,
                           ClientProfileRepository clientProfileRepository,
                           org.springframework.security.crypto.password.PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.clientProfileRepository = clientProfileRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserProfileResponse getProfile(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));

        ClientProfile profile = clientProfileRepository.findByUserEmail(email).orElse(null);

        UserProfileResponse response = new UserProfileResponse();
        response.setEmail(user.getEmail());
        response.setFullName(user.getFullName());
        response.setPhone(user.getPhone());
        response.setAvatarUrl(user.getAvatarUrl());
        response.setRole(user.getRole());
        response.setStatus(user.getStatus());

        if (profile != null) {
            response.setGender(profile.getGender());
            response.setHeightCm(profile.getHeightCm());
            response.setWeightKg(profile.getWeightKg());
            response.setGoal(profile.getGoal());
            response.setInjuryHistory(profile.getInjuryHistory());
        }
        return response;
    }

    @Override
    public UserProfileResponse updateProfile(String email, UserProfileRequest request) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));

        if (request.getFullName() != null) user.setFullName(request.getFullName());
        if (request.getPhone() != null) user.setPhone(request.getPhone());
        if (request.getAvatarUrl() != null) user.setAvatarUrl(request.getAvatarUrl());
        userRepository.save(user);

        ClientProfile profile = clientProfileRepository.findByUserEmail(email)
                .orElseGet(() -> ClientProfile.builder().userEmail(email).build());

        if (request.getGender() != null) profile.setGender(request.getGender());
        if (request.getHeightCm() != null) profile.setHeightCm(request.getHeightCm());
        if (request.getWeightKg() != null) profile.setWeightKg(request.getWeightKg());
        if (request.getGoal() != null) profile.setGoal(request.getGoal());
        if (request.getInjuryHistory() != null) profile.setInjuryHistory(request.getInjuryHistory());
        clientProfileRepository.save(profile);

        return getProfile(email);
    }

    @Override
    public void changePassword(String email, String currentPassword, String newPassword) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));

        // Hỗ trợ dữ liệu seed cũ (text thuần) và tài khoản mới (BCrypt)
        String stored = user.getPasswordHash();
        boolean matches = stored != null && stored.startsWith("$2")
                ? passwordEncoder.matches(currentPassword, stored)
                : currentPassword.equals(stored);
        if (!matches) {
            throw new RuntimeException("Mật khẩu hiện tại không đúng");
        }

        // Luôn lưu mật khẩu mới dưới dạng BCrypt
        user.setPasswordHash(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }
}