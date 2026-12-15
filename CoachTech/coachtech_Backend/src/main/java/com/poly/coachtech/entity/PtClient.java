package com.poly.coachtech.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Quan hệ PT - học viên (UC-15). Chỉ được tạo từ course_request đã APPROVED.
 */
@Entity
@Table(name = "pt_clients")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PtClient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "pt_email", nullable = false, length = 150)
    private String ptEmail;

    @Column(name = "client_email", nullable = false, length = 150)
    private String clientEmail;

    @Column(name = "request_id", nullable = false)
    private Long requestId;

    @Column(name = "pt_notes", columnDefinition = "NVARCHAR(MAX)")
    private String ptNotes;

    @Column(name = "status", nullable = false, length = 20)
    private String status; // ACTIVE, COMPLETED, CANCELLED
}
