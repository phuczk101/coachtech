package com.poly.coachtech.service.impl;

import com.poly.coachtech.dto.AuthResponse;
import com.poly.coachtech.entity.ClientProfile;
import com.poly.coachtech.entity.PasswordResetToken;
import com.poly.coachtech.entity.User;
import com.poly.coachtech.exception.ForbiddenException;
import com.poly.coachtech.exception.UnauthorizedException;
import com.poly.coachtech.repository.ClientProfileRepository;
import com.poly.coachtech.repository.PasswordResetTokenRepository;
import com.poly.coachtech.repository.UserRepository;
import com.poly.coachtech.security.JwtUtil;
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
    private final JwtUtil jwtUtil;

    /**
     * UC-01: đăng ký. Luôn gán role CLIENT, không nhận role từ client.
     * Mật khẩu được mã hóa BCrypt trước khi lưu.
     */
    @Override
    public AuthResponse register(String email, String password, String fullName, String phone) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email đã tồn tại");
        }

        User user = User.builder()
                .email(email)
                .passwordHash(passwordEncoder.encode(password))
                .fullName(fullName)
                .phone(phone)
                .role("CLIENT")
                .status("ACTIVE")
                .build();
        userRepository.save(user);

        ClientProfile profile = ClientProfile.builder().userEmail(email).build();
        clientProfileRepository.save(profile);

        return AuthResponse.builder()
                .token(jwtUtil.generateToken(email, "CLIENT"))
                .email(email)
                .fullName(fullName)
                .role("CLIENT")
                .status("ACTIVE")
                .build();
    }

    /**
     * UC-02: đăng nhập.
     * - Sai email/mật khẩu -> 401
     * - Tài khoản LOCKED  -> 403
     */
    @Override
    public AuthResponse login(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UnauthorizedException("Email hoặc mật khẩu không đúng"));

        if ("LOCKED".equals(user.getStatus())) {
            throw new ForbiddenException("Tài khoản đã bị khóa. Vui lòng liên hệ quản trị viên.");
        }

        if (!passwordMatches(password, user.getPasswordHash())) {
            throw new UnauthorizedException("Email hoặc mật khẩu không đúng");
        }

        return AuthResponse.builder()
                .token(jwtUtil.generateToken(user.getEmail(), user.getRole()))
                .email(user.getEmail())
                .fullName(user.getFullName())
                .role(user.getRole())
                .status(user.getStatus())
                .build();
    }

    @Override
    public void forgotPassword(String email) {
        if (userRepository.findByEmail(email).isEmpty()) {
            throw new RuntimeException("Email không tồn tại trong hệ thống");
        }

        String token = UUID.randomUUID().toString();
        tokenRepository.save(PasswordResetToken.builder()
                .email(email)
                .token(token)
                .expiryDate(LocalDateTime.now().plusHours(1))
                .used(false)
                .build());

        // Demo: in mã reset ra console (thực tế sẽ gửi email)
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

        user.setPasswordHash(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        resetToken.setUsed(true);
        tokenRepository.save(resetToken);
    }

    @Override
    public void logout() {
        // JWT stateless: frontend xóa token là đủ. Có thể bổ sung blacklist sau.
    }

    /**
     * So khớp mật khẩu hỗ trợ dữ liệu seed cũ (text thuần) và tài khoản mới (BCrypt).
     */
    private boolean passwordMatches(String raw, String stored) {
        if (stored == null) return false;
        if (stored.startsWith("$2")) {
            return passwordEncoder.matches(raw, stored);
        }
        return raw.equals(stored);
    }
}
