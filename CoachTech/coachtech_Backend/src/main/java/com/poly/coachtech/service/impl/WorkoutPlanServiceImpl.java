package com.poly.coachtech.service.impl;

import com.poly.coachtech.dto.ProgressRequest;
import com.poly.coachtech.entity.WorkoutPlan;
import com.poly.coachtech.entity.WorkoutPlanItem;
import com.poly.coachtech.repository.WorkoutPlanItemRepository;
import com.poly.coachtech.repository.WorkoutPlanRepository;
import com.poly.coachtech.service.WorkoutPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Transactional
public class WorkoutPlanServiceImpl implements WorkoutPlanService {

    private final WorkoutPlanRepository planRepository;
    private final WorkoutPlanItemRepository itemRepository;

    // ================= Lịch tập =================

    @Override
    @Transactional(readOnly = true)
    public List<WorkoutPlan> findByOwner(String clientEmail) {
        return planRepository.findByOwnerClientEmail(clientEmail);
    }

    @Override
    @Transactional(readOnly = true)
    public List<WorkoutPlan> findByCreator(String ptEmail) {
        return planRepository.findByCreatedByEmail(ptEmail);
    }

    @Override
    @Transactional(readOnly = true)
    public WorkoutPlan findById(Long id) {
        return planRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lịch tập với id: " + id));
    }

    @Override
    public WorkoutPlan create(WorkoutPlan plan) {
        if (plan.getTitle() == null || plan.getTitle().isBlank()) {
            throw new RuntimeException("Tiêu đề lịch tập không được để trống");
        }
        if (plan.getCreatedByEmail() == null || plan.getCreatedByEmail().isBlank()) {
            throw new RuntimeException("createdByEmail không được để trống");
        }
        // Không truyền owner -> lịch cá nhân của người tạo
        if (plan.getOwnerClientEmail() == null || plan.getOwnerClientEmail().isBlank()) {
            plan.setOwnerClientEmail(plan.getCreatedByEmail());
        }
        if (plan.getIsTemplate() == null) plan.setIsTemplate(false);

        if (plan.getItems() != null) {
            plan.getItems().forEach(item -> item.setPlan(plan));
        }
        return planRepository.save(plan);
    }

    @Override
    public WorkoutPlan update(Long id, String actorEmail, WorkoutPlan dto) {
        WorkoutPlan plan = findById(id);
        requireCreator(plan, actorEmail, "sửa");

        if (dto.getTitle() != null) plan.setTitle(dto.getTitle());
        if (dto.getDescription() != null) plan.setDescription(dto.getDescription());
        if (dto.getCustomColumns() != null) plan.setCustomColumns(dto.getCustomColumns());
        if (dto.getStartDate() != null) plan.setStartDate(dto.getStartDate());
        if (dto.getEndDate() != null) plan.setEndDate(dto.getEndDate());
        return planRepository.save(plan);
    }

    @Override
    public void delete(Long id, String actorEmail) {
        WorkoutPlan plan = findById(id);
        requireCreator(plan, actorEmail, "xóa");
        planRepository.delete(plan);
    }

    // ================= Dòng bài tập =================

    @Override
    public WorkoutPlanItem addItem(Long planId, String actorEmail, WorkoutPlanItem item) {
        WorkoutPlan plan = findById(planId);
        requireCreator(plan, actorEmail, "thêm bài tập vào");

        if (item.getCustomExerciseName() == null || item.getCustomExerciseName().isBlank()) {
            throw new RuntimeException("Tên bài tập không được để trống");
        }
        if (item.getDayLabel() == null || item.getDayLabel().isBlank()) {
            throw new RuntimeException("Ngày / buổi tập không được để trống");
        }
        item.setId(null);
        item.setPlan(plan);
        if (item.getIsCompleted() == null) item.setIsCompleted(false);
        if (item.getRowOrder() == null) item.setRowOrder(0);
        return itemRepository.save(item);
    }

    @Override
    public WorkoutPlanItem updateItem(Long itemId, String actorEmail, WorkoutPlanItem dto) {
        WorkoutPlanItem item = getItem(itemId);
        requireCreator(item.getPlan(), actorEmail, "sửa");

        if (dto.getCustomExerciseName() != null) item.setCustomExerciseName(dto.getCustomExerciseName());
        if (dto.getDayLabel() != null) item.setDayLabel(dto.getDayLabel());
        if (dto.getRowOrder() != null) item.setRowOrder(dto.getRowOrder());
        if (dto.getSets() != null) item.setSets(dto.getSets());
        if (dto.getReps() != null) item.setReps(dto.getReps());
        if (dto.getRestTime() != null) item.setRestTime(dto.getRestTime());
        if (dto.getExtraCells() != null) item.setExtraCells(dto.getExtraCells());
        if (dto.getExerciseId() != null) item.setExerciseId(dto.getExerciseId());
        return itemRepository.save(item);
    }

    @Override
    public void deleteItem(Long itemId, String actorEmail) {
        WorkoutPlanItem item = getItem(itemId);
        requireCreator(item.getPlan(), actorEmail, "xóa");
        itemRepository.delete(item);
    }

    @Override
    public WorkoutPlanItem updateProgress(Long itemId, String actorEmail, ProgressRequest request) {
        WorkoutPlanItem item = getItem(itemId);
        WorkoutPlan plan = item.getPlan();
        // Người tạo (PT) hoặc chủ lịch (client) đều được cập nhật tiến độ
        if (!Objects.equals(actorEmail, plan.getCreatedByEmail())
                && !Objects.equals(actorEmail, plan.getOwnerClientEmail())) {
            throw new com.poly.coachtech.exception.ForbiddenException(
                    "Bạn không có quyền cập nhật tiến độ lịch này");
        }

        if (request.getIsCompleted() != null) item.setIsCompleted(request.getIsCompleted());
        if (request.getActualResult() != null) item.setActualResult(request.getActualResult());
        if (request.getClientNote() != null) item.setClientNote(request.getClientNote());
        return itemRepository.save(item);
    }

    @Override
    public WorkoutPlanItem updateFeedback(Long itemId, String actorEmail, String feedback) {
        WorkoutPlanItem item = getItem(itemId);
        requireCreator(item.getPlan(), actorEmail, "gửi feedback cho");
        item.setPtFeedback(feedback);
        return itemRepository.save(item);
    }

    // ================= Helpers =================

    private WorkoutPlanItem getItem(Long itemId) {
        return itemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bài tập trong lịch với id: " + itemId));
    }

    /**
     * Chỉ người tạo lịch mới được sửa cấu trúc / xóa.
     * Với lịch PT giao, client (owner) sẽ bị chặn ở đây (UC-12).
     */
    private void requireCreator(WorkoutPlan plan, String actorEmail, String action) {
        if (actorEmail == null || !actorEmail.equals(plan.getCreatedByEmail())) {
            throw new com.poly.coachtech.exception.ForbiddenException(
                    "Bạn không có quyền " + action + " nội dung lịch này (lịch do PT giao chỉ được cập nhật tiến độ)");
        }
    }
}
