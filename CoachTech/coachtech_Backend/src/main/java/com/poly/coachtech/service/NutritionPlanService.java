package com.poly.coachtech.service;

import com.poly.coachtech.entity.NutritionPlan;

import java.util.List;

/**
 * UC-10 (thực đơn cá nhân), UC-12 (PT giao - chỉ xem), UC-17 (PT tạo/gán).
 */
public interface NutritionPlanService {

    List<NutritionPlan> findByOwner(String clientEmail);

    List<NutritionPlan> findByCreator(String ptEmail);

    NutritionPlan findById(Long id);

    NutritionPlan create(NutritionPlan plan);

    NutritionPlan update(Long id, String actorEmail, NutritionPlan dto);

    void delete(Long id, String actorEmail);

    /** UC-18: PT ghi feedback cho kế hoạch dinh dưỡng. */
    NutritionPlan updateFeedback(Long id, String actorEmail, String feedback);
}
