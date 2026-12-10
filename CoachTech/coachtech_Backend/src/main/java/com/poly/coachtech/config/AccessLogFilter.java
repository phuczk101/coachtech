package com.poly.coachtech.config;

import com.poly.coachtech.entity.AccessLog;
import com.poly.coachtech.repository.AccessLogRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.LocalDateTime;

/**
 * Ghi lại mỗi lượt gọi API vào bảng access_logs để UC-21 có dữ liệu thật.
 * Bỏ qua preflight OPTIONS và các request không phải /api/**.
 */
@Component
@RequiredArgsConstructor
public class AccessLogFilter extends OncePerRequestFilter {

    private final AccessLogRepository accessLogRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        try {
            filterChain.doFilter(request, response);
        } finally {
            record(request);
        }
    }

    private void record(HttpServletRequest request) {
        String uri = request.getRequestURI();
        if (!uri.startsWith("/api/") || "OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return;
        }
        try {
            accessLogRepository.save(AccessLog.builder()
                    .userEmail(null) // chưa có đăng nhập thật -> tạm coi là khách
                    .ipAddress(request.getRemoteAddr())
                    .endpoint(request.getMethod() + " " + uri)
                    .accessedAt(LocalDateTime.now())
                    .build());
        } catch (Exception ignored) {
            // Không để việc ghi log làm hỏng request chính
        }
    }
}
