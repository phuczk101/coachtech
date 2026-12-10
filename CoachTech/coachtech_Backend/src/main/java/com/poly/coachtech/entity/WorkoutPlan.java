// package com.poly.coachtech.entity;

// import jakarta.persistence.*;
// import lombok.*;
// import java.time.LocalDate;
// import java.util.ArrayList;
// import java.util.List;

// @Entity
// @Table(name = "workout_plans")
// @Getter
// @Setter
// @NoArgsConstructor
// @AllArgsConstructor
// @Builder
// public class WorkoutPlan {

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

//     @Column(name = "custom_columns", columnDefinition = "NVARCHAR(MAX)")
//     private String customColumns; // JSON string: ["Tempo", "RPE"]

//     @Column(name = "start_date")
//     private LocalDate startDate;

//     @Column(name = "end_date")
//     private LocalDate endDate;

//     @OneToMany(mappedBy = "plan", cascade = CascadeType.ALL, orphanRemoval = true)
//     @OrderBy("rowOrder ASC, id ASC")
//     @Builder.Default
//     @ToString.Exclude
//     @EqualsAndHashCode.Exclude
//     private List<WorkoutPlanItem> items = new ArrayList<>();
// }
