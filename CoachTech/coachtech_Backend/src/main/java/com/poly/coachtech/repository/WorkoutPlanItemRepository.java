package com.poly.coachtech.repository;

import com.poly.coachtech.entity.WorkoutPlanItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkoutPlanItemRepository extends JpaRepository<WorkoutPlanItem, Long> {

    // Dùng dấu "_" để đi qua quan hệ plan -> id (tránh nhầm với getter planId)
    List<WorkoutPlanItem> findByPlan_IdOrderByRowOrderAsc(Long planId);
}
