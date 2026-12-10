package com.poly.coachtech.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Một bản ghi lượt truy cập (phục vụ UC-21).
 * userEmail = null nghĩa là khách (guest) chưa đăng nhập.
 */
@Entity
@Table(name = "access_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccessLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_email", length = 150)
    private String userEmail;

    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    @Column(name = "endpoint", length = 255)
    private String endpoint;

    @Column(name = "accessed_at", nullable = false)
    private LocalDateTime accessedAt;
}
