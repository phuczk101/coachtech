package com.poly.coachtech.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

/**
 * Một dòng bài tập trong lịch tập.
 * Các cột is_completed / actual_result / client_note / pt_feedback là phần tiến độ (UC-13, UC-18).
 */
@Entity
@Table(name = "workout_plan_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkoutPlanItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "plan_id", nullable = false)
    @JsonIgnore // tránh vòng lặp JSON (plan -> items -> plan)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private WorkoutPlan plan;

    @Column(name = "exercise_id")
    private Long exerciseId;

    @Column(name = "custom_exercise_name", nullable = false, length = 150)
    private String customExerciseName;

    @Column(name = "day_label", nullable = false, length = 50)
    private String dayLabel;

    @Column(name = "row_order", nullable = false)
    @Builder.Default
    private Integer rowOrder = 0;

    @Column(name = "sets", length = 30)
    private String sets;

    @Column(name = "reps", length = 30)
    private String reps;

    @Column(name = "rest_time", length = 30)
    private String restTime;

    @Column(name = "extra_cells", columnDefinition = "NVARCHAR(MAX)")
    private String extraCells;

    @Column(name = "is_completed", nullable = false)
    @Builder.Default
    private Boolean isCompleted = false;

    @Column(name = "actual_result", length = 100)
    private String actualResult;

    @Column(name = "client_note", columnDefinition = "NVARCHAR(MAX)")
    private String clientNote;

    @Column(name = "pt_feedback", columnDefinition = "NVARCHAR(MAX)")
    private String ptFeedback;

    /** Tiện cho frontend biết dòng thuộc lịch nào mà không cần serialize cả plan. */
    public Long getPlanId() {
        return plan == null ? null : plan.getId();
    }
}
