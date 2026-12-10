package com.poly.coachtech.repository;

import com.poly.coachtech.entity.Exercise;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ExerciseRepository extends JpaRepository<Exercise, Long> {

    Optional<Exercise> findById(Long id);

    boolean existsById(Long id);

    /**
     * Tìm kiếm bài tập theo tên HOẶC nhóm cơ (không phân biệt hoa thường).
     * Dùng khi Admin lọc kho bài tập.
     */
    List<Exercise> findByNameContainingIgnoreCaseOrMuscleGroupContainingIgnoreCase(
            String name, String muscleGroup);
}
