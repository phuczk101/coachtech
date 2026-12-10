// package com.poly.coachtech.entity;

// import jakarta.persistence.*;
// import lombok.*;
// import java.time.LocalDate;

// @Entity
// @Table(name = "nutrition_plans")
// @Getter
// @Setter
// @NoArgsConstructor
// @AllArgsConstructor
// @Builder
// public class NutritionPlan {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @Column(name = "title", length = 150, nullable = false, columnDefinition = "NVARCHAR(150)")
//     private String title;

//     @Column(name = "description", columnDefinition = "NVARCHAR(MAX)")
//     private String description;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "owner_client_id")
//     @ToString.Exclude
//     @EqualsAndHashCode.Exclude
//     private User ownerClient;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "created_by_id", nullable = false)
//     @ToString.Exclude
//     @EqualsAndHashCode.Exclude
//     private User createdBy;

//     @Column(name = "is_template", nullable = false)
//     private Boolean isTemplate = false;

//     @Column(name = "grid_schema", nullable = false, columnDefinition = "NVARCHAR(MAX)")
//     private String gridSchema; // JSON array string

//     @Column(name = "grid_rows", nullable = false, columnDefinition = "NVARCHAR(MAX)")
//     private String gridRows; // JSON array of objects string

//     @Column(name = "pt_feedback", columnDefinition = "NVARCHAR(MAX)")
//     private String ptFeedback;

//     @Column(name = "start_date")
//     private LocalDate startDate;

//     @Column(name = "end_date")
//     private LocalDate endDate;
// }
