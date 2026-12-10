package com.poly.coachtech.service.impl;

import com.poly.coachtech.dto.AuthResponse;
import com.poly.coachtech.entity.ClientProfile;
import com.poly.coachtech.entity.PasswordResetToken;
import com.poly.coachtech.entity.User;
import com.poly.coachtech.repository.ClientProfileRepository;
import com.poly.coachtech.repository.PasswordResetTokenRepository;
import com.poly.coachtech.repository.UserRepository;
import com.poly.coachtech.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final ClientProfileRepository clientProfileRepository;
    private final PasswordResetTokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthResponse register(String email, String password, String fullName, String phone) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email đã tồn tại");
        }

        User user = User.builder()
                .email(email)
                .passwordHash(password) // Lưu text thuần tạm thời để test dễ dàng
                .fullName(fullName)
                .phone(phone)
                .role("CLIENT")
                .status("ACTIVE")
                .build();
        userRepository.save(user);

        ClientProfile profile = ClientProfile.builder()
                .userEmail(email)
                .build();
        clientProfileRepository.save(profile);

        return AuthResponse.builder()
                .token("demo-token-" + email)
                .email(email)
                .fullName(fullName)
                .role("CLIENT")
                .status("ACTIVE")
                .build();
    }

    @Override
    public AuthResponse login(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email không tồn tại"));

        if ("LOCKED".equals(user.getStatus())) {
            throw new RuntimeException("Tài khoản đã bị khóa. Vui lòng liên hệ quản trị viên.");
        }

        // Hỗ trợ cả mật khẩu đã mã hóa BCrypt (tài khoản tạo mới)
        // và mật khẩu text thuần (dữ liệu seed cũ để test).
        String stored = user.getPasswordHash();
        boolean passwordOk = stored != null && stored.startsWith("$2")
                ? passwordEncoder.matches(password, stored)
                : password.equals(stored);
        if (!passwordOk) {
            throw new RuntimeException("Mật khẩu không đúng");
        }

        return AuthResponse.builder()
                .token("demo-token-" + email)
                .email(user.getEmail())
                .fullName(user.getFullName())
                .role(user.getRole())
                .status(user.getStatus())
                .build();
    }

    @Override
    public void forgotPassword(String email) {
        if (!userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email không tồn tại trong hệ thống");
        }

        String token = UUID.randomUUID().toString();
        PasswordResetToken resetToken = PasswordResetToken.builder()
                .email(email)
                .token(token)
                .expiryDate(LocalDateTime.now().plusHours(1))
                .used(false)
                .build();
        tokenRepository.save(resetToken);

        System.out.println("=== MÃ RESET MẬT KHẨU cho " + email + ": " + token + " ===");
    }

    @Override
    public void resetPassword(String email, String token, String newPassword) {
        PasswordResetToken resetToken = tokenRepository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Mã xác thực không hợp lệ"));

        if (!email.equals(resetToken.getEmail())) {
            throw new RuntimeException("Mã xác thực không khớp với email");
        }

        if (resetToken.isUsed()) {
            throw new RuntimeException("Mã xác thực đã được sử dụng");
        }

        if (resetToken.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Mã xác thực đã hết hạn");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));

        user.setPasswordHash(newPassword);
        userRepository.save(user);

        resetToken.setUsed(true);
        tokenRepository.save(resetToken);
    }

    @Override
    public void logout() {
        // Stateless demo: không cần làm gì
    }
}