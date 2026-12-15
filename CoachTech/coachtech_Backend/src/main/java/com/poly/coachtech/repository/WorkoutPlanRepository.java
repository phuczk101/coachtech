package com.poly.coachtech.repository;

import com.poly.coachtech.entity.WorkoutPlan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkoutPlanRepository extends JpaRepository<WorkoutPlan, Long> {

    List<WorkoutPlan> findByOwnerClientEmail(String ownerClientEmail);

    List<WorkoutPlan> findByCreatedByEmail(String createdByEmail);
}
