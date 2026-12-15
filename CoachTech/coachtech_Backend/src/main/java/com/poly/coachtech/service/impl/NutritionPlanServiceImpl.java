package com.poly.coachtech.service.impl;

import com.poly.coachtech.entity.NutritionPlan;
import com.poly.coachtech.repository.NutritionPlanRepository;
import com.poly.coachtech.service.NutritionPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class NutritionPlanServiceImpl implements NutritionPlanService {

    private final NutritionPlanRepository planRepository;

    @Override
    @Transactional(readOnly = true)
    public List<NutritionPlan> findByOwner(String clientEmail) {
        return planRepository.findByOwnerClientEmail(clientEmail);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NutritionPlan> findByCreator(String ptEmail) {
        return planRepository.findByCreatedByEmail(ptEmail);
    }

    @Override
    @Transactional(readOnly = true)
    public NutritionPlan findById(Long id) {
        return planRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy kế hoạch dinh dưỡng với id: " + id));
    }

    @Override
    public NutritionPlan create(NutritionPlan plan) {
        if (plan.getTitle() == null || plan.getTitle().isBlank()) {
            throw new RuntimeException("Tiêu đề kế hoạch dinh dưỡng không được để trống");
        }
        if (plan.getCreatedByEmail() == null || plan.getCreatedByEmail().isBlank()) {
            throw new RuntimeException("createdByEmail không được để trống");
        }
        if (plan.getGridSchema() == null || plan.getGridSchema().isBlank()) {
            throw new RuntimeException("gridSchema không được để trống");
        }
        if (plan.getGridRows() == null || plan.getGridRows().isBlank()) {
            throw new RuntimeException("gridRows không được để trống");
        }
        if (plan.getOwnerClientEmail() == null || plan.getOwnerClientEmail().isBlank()) {
            plan.setOwnerClientEmail(plan.getCreatedByEmail());
        }
        if (plan.getIsTemplate() == null) plan.setIsTemplate(false);
        return planRepository.save(plan);
    }

    @Override
    public NutritionPlan update(Long id, String actorEmail, NutritionPlan dto) {
        NutritionPlan plan = findById(id);
        requireCreator(plan, actorEmail, "sửa");

        if (dto.getTitle() != null) plan.setTitle(dto.getTitle());
        if (dto.getDescription() != null) plan.setDescription(dto.getDescription());
        if (dto.getGridSchema() != null) plan.setGridSchema(dto.getGridSchema());
        if (dto.getGridRows() != null) plan.setGridRows(dto.getGridRows());
        if (dto.getStartDate() != null) plan.setStartDate(dto.getStartDate());
        if (dto.getEndDate() != null) plan.setEndDate(dto.getEndDate());
        return planRepository.save(plan);
    }

    @Override
    public void delete(Long id, String actorEmail) {
        NutritionPlan plan = findById(id);
        requireCreator(plan, actorEmail, "xóa");
        planRepository.delete(plan);
    }

    @Override
    public NutritionPlan updateFeedback(Long id, String actorEmail, String feedback) {
        NutritionPlan plan = findById(id);
        requireCreator(plan, actorEmail, "gửi feedback cho");
        plan.setPtFeedback(feedback);
        return planRepository.save(plan);
    }

    /** UC-12: client không được sửa/xóa kế hoạch do PT giao. */
    private void requireCreator(NutritionPlan plan, String actorEmail, String action) {
        if (actorEmail == null || !actorEmail.equals(plan.getCreatedByEmail())) {
            throw new com.poly.coachtech.exception.ForbiddenException(
                    "Bạn không có quyền " + action + " nội dung kế hoạch này (kế hoạch do PT giao chỉ được xem)");
        }
    }
}
