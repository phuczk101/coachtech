package com.poly.coachtech.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * Kế hoạch dinh dưỡng (UC-10/12/17).
 * createdByEmail == ownerClientEmail -> cá nhân; khác -> PT giao cho client.
 */
@Entity
@Table(name = "nutrition_plans")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NutritionPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false, length = 150)
    private String title;

    @Column(name = "description", columnDefinition = "NVARCHAR(MAX)")
    private String description;

    @Column(name = "owner_client_email", length = 150)
    private String ownerClientEmail;

    @Column(name = "created_by_email", nullable = false, length = 150)
    private String createdByEmail;

    @Column(name = "is_template", nullable = false)
    @Builder.Default
    private Boolean isTemplate = false;

    @Column(name = "grid_schema", nullable = false, columnDefinition = "NVARCHAR(MAX)")
    private String gridSchema;

    @Column(name = "grid_rows", nullable = false, columnDefinition = "NVARCHAR(MAX)")
    private String gridRows;

    @Column(name = "pt_feedback", columnDefinition = "NVARCHAR(MAX)")
    private String ptFeedback;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;
}
