package com.poly.coachtech.impl;

import com.poly.coachtech.entity.Exercise;
import com.poly.coachtech.repository.ExerciseRepository;
import com.poly.coachtech.service.ExerciseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ExerciseServiceImpl implements ExerciseService {

    private final ExerciseRepository exerciseRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Exercise> findAll() {
        return exerciseRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Exercise> search(String keyword, String muscleGroup, String equipment) {
        String kw = keyword == null ? "" : keyword.trim().toLowerCase();
        String muscle = muscleGroup == null ? "" : muscleGroup.trim().toLowerCase();
        String equip = equipment == null ? "" : equipment.trim().toLowerCase();

        return exerciseRepository.findAll().stream()
                .filter(e -> kw.isEmpty()
                        || contains(e.getName(), kw)
                        || contains(e.getMuscleGroup(), kw))
                .filter(e -> muscle.isEmpty() || contains(e.getMuscleGroup(), muscle))
                .filter(e -> equip.isEmpty() || contains(e.getEquipment(), equip))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Exercise findById(Long id) {
        return exerciseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bài tập với id: " + id));
    }

    @Override
    public Exercise create(Exercise entity) {
        validate(entity);
        entity.setId(null); // luôn tạo mới
        return exerciseRepository.save(entity);
    }

    @Override
    public Exercise update(Long id, Exercise entity) {
        Exercise existing = findById(id);

        if (entity.getName() != null) existing.setName(entity.getName());
        if (entity.getMuscleGroup() != null) existing.setMuscleGroup(entity.getMuscleGroup());
        if (entity.getSynergistMuscles() != null) existing.setSynergistMuscles(entity.getSynergistMuscles());
        if (entity.getEquipment() != null) existing.setEquipment(entity.getEquipment());
        if (entity.getInstructions() != null) existing.setInstructions(entity.getInstructions());
        if (entity.getInjuryWarnings() != null) existing.setInjuryWarnings(entity.getInjuryWarnings());
        if (entity.getMediaUrl() != null) existing.setMediaUrl(entity.getMediaUrl());
        if (entity.getCreatedBy() != null) existing.setCreatedBy(entity.getCreatedBy());

        validate(existing);
        return exerciseRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        Exercise existing = findById(id);
        exerciseRepository.delete(existing);
    }

    // ================= Helpers =================

    private boolean contains(String value, String keyword) {
        return value != null && value.toLowerCase().contains(keyword);
    }

    /** Kiểm tra dữ liệu bắt buộc trước khi lưu. */
    private void validate(Exercise entity) {
        if (entity.getName() == null || entity.getName().isBlank()) {
            throw new RuntimeException("Tên bài tập không được để trống");
        }
        if (entity.getMuscleGroup() == null || entity.getMuscleGroup().isBlank()) {
            throw new RuntimeException("Nhóm cơ chính không được để trống");
        }
        if (entity.getInstructions() == null || entity.getInstructions().isBlank()) {
            throw new RuntimeException("Hướng dẫn kỹ thuật không được để trống");
        }
    }
}
