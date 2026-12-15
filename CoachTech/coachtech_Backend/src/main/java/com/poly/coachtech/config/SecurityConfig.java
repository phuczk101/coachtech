package com.poly.coachtech.config;

import com.poly.coachtech.security.JwtAuthenticationFilter;
import com.poly.coachtech.security.RestAccessDeniedHandler;
import com.poly.coachtech.security.RestAuthenticationEntryPoint;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

/**
 * Cấu hình bảo mật thật (JWT + phân quyền theo role).
 *
 * Muốn tạm quay lại chế độ mở để test nhanh:
 * đặt app.security.open-mode=true trong application.properties.
 */
@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final RestAuthenticationEntryPoint authenticationEntryPoint;
    private final RestAccessDeniedHandler accessDeniedHandler;

    /** true = tạm mở toàn quyền để test nhanh (giống lúc dev trước đây). */
    @Value("${app.security.open-mode:false}")
    private boolean openMode;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .exceptionHandling(ex -> ex
                .authenticationEntryPoint(authenticationEntryPoint)
                .accessDeniedHandler(accessDeniedHandler))
            .authorizeHttpRequests(auth -> {
                if (openMode) {
                    // CHẾ ĐỘ MỞ: dùng khi cần test nhanh, tắt bằng app.security.open-mode=false
                    auth.anyRequest().permitAll();
                    return;
                }
                auth
                // ---------- Công khai cho Guest ----------
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                .requestMatchers("/error").permitAll()
                .requestMatchers(HttpMethod.POST,
                        "/api/auth/register", "/api/auth/login",
                        "/api/auth/forgot-password", "/api/auth/reset-password").permitAll()
                // UC-07/08: xem kho bài tập công khai
                .requestMatchers(HttpMethod.GET, "/api/exercises", "/api/exercises/**").permitAll()

                // ---------- Admin ----------
                .requestMatchers("/api/admin/**").hasRole("ADMIN")
                // UC-19: CRUD kho bài tập chỉ Admin
                .requestMatchers("/api/exercises/**").hasRole("ADMIN")

                // ---------- PT ----------
                // Client cần xem danh sách PT của mình (dashboard) -> cho phép GET
                .requestMatchers(HttpMethod.GET, "/api/pt-clients/client/**").authenticated()
                // UC-15: quản lý học viên (còn lại chỉ PT/Admin)
                .requestMatchers("/api/pt-clients/**").hasAnyRole("PT", "ADMIN")

                // ---------- Đã đăng nhập (CLIENT / PT / ADMIN) ----------
                .requestMatchers(
                        "/api/auth/logout",
                        "/api/users/**",
                        "/api/pts",
                        "/api/course-requests/**",
                        "/api/workout-plans/**",
                        "/api/nutrition-plans/**").authenticated()

                .anyRequest().authenticated();
            })
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        // Dev: chấp nhận mọi origin (localhost, 127.0.0.1, đổi port).
        // Production: thay bằng origin cụ thể, ví dụ List.of("http://localhost:5173").
        configuration.setAllowedOriginPatterns(List.of("*"));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
