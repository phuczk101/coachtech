// package com.poly.coachtech.entity;


// import jakarta.persistence.*;
// import lombok.*;

// @Entity
// @Table(name = "workout_plan_items")
// @Getter
// @Setter
// @NoArgsConstructor
// @AllArgsConstructor
// @Builder
// public class WorkoutPlanItem {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "plan_id", nullable = false)
//     @ToString.Exclude
//     @EqualsAndHashCode.Exclude
//     private WorkoutPlan plan;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "exercise_id")
//     @ToString.Exclude
//     @EqualsAndHashCode.Exclude
//     private Exercise exercise;

//     @Column(name = "custom_exercise_name", length = 150, nullable = false, columnDefinition = "NVARCHAR(150)")
//     private String customExerciseName;

//     @Column(name = "day_label", length = 50, nullable = false, columnDefinition = "NVARCHAR(50)")
//     private String dayLabel;

//     @Column(name = "row_order", nullable = false)
//     private Integer rowOrder = 0;

//     @Column(name = "sets", length = 30, columnDefinition = "NVARCHAR(30)")
//     private String sets;

//     @Column(name = "reps", length = 30, columnDefinition = "NVARCHAR(30)")
//     private String reps;

//     @Column(name = "rest_time", length = 30, columnDefinition = "NVARCHAR(30)")
//     private String restTime;

//     @Column(name = "extra_cells", columnDefinition = "NVARCHAR(MAX)")
//     private String extraCells; // JSON object string

//     @Column(name = "is_completed", nullable = false)
//     private Boolean isCompleted = false;

//     @Column(name = "actual_result", length = 100, columnDefinition = "NVARCHAR(100)")
//     private String actualResult;

//     @Column(name = "client_note", columnDefinition = "NVARCHAR(MAX)")
//     private String clientNote;

//     @Column(name = "pt_feedback", columnDefinition = "NVARCHAR(MAX)")
//     private String ptFeedback;
// }
