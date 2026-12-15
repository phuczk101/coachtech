package com.poly.coachtech.repository;

import com.poly.coachtech.entity.NutritionPlan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NutritionPlanRepository extends JpaRepository<NutritionPlan, Long> {

    List<NutritionPlan> findByOwnerClientEmail(String ownerClientEmail);

    List<NutritionPlan> findByCreatedByEmail(String createdByEmail);
}
