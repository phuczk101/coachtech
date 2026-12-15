package com.poly.coachtech.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Lịch tập (UC-09/12/13/16/18).
 * createdByEmail == ownerClientEmail  -> lịch cá nhân (client tự tạo).
 * createdByEmail là PT, ownerClientEmail là client -> lịch PT giao.
 */
@Entity
@Table(name = "workout_plans")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkoutPlan {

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

    @Column(name = "custom_columns", columnDefinition = "NVARCHAR(MAX)")
    private String customColumns;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @OneToMany(mappedBy = "plan", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("rowOrder ASC, id ASC")
    @Builder.Default
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<WorkoutPlanItem> items = new ArrayList<>();
}
