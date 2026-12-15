package com.poly.coachtech.service;

import com.poly.coachtech.dto.ProgressRequest;
import com.poly.coachtech.entity.WorkoutPlan;
import com.poly.coachtech.entity.WorkoutPlanItem;

import java.util.List;

/**
 * UC-09 (lịch cá nhân), UC-12 (lịch PT giao - chỉ xem), UC-13 (tiến độ),
 * UC-16 (PT tạo lịch cho học viên), UC-18 (PT feedback).
 */
public interface WorkoutPlanService {

    List<WorkoutPlan> findByOwner(String clientEmail);

    List<WorkoutPlan> findByCreator(String ptEmail);

    WorkoutPlan findById(Long id);

    WorkoutPlan create(WorkoutPlan plan);

    WorkoutPlan update(Long id, String actorEmail, WorkoutPlan dto);

    void delete(Long id, String actorEmail);

    WorkoutPlanItem addItem(Long planId, String actorEmail, WorkoutPlanItem item);

    WorkoutPlanItem updateItem(Long itemId, String actorEmail, WorkoutPlanItem dto);

    void deleteItem(Long itemId, String actorEmail);

    /** UC-13: Client đánh dấu hoàn thành + ghi kết quả/ghi chú (không sửa cấu trúc). */
    WorkoutPlanItem updateProgress(Long itemId, String actorEmail, ProgressRequest request);

    /** UC-18: PT ghi feedback cho một dòng lịch tập. */
    WorkoutPlanItem updateFeedback(Long itemId, String actorEmail, String feedback);
}
