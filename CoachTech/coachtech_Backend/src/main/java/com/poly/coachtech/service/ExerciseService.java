package com.poly.coachtech.service;

import com.poly.coachtech.entity.Exercise;

import java.util.List;

/**
 * Service quản lý nghiệp vụ kho bài tập (UC-19).
 */
public interface ExerciseService {

    List<Exercise> findAll();

    /** Tìm theo từ khóa (tên hoặc nhóm cơ). Nếu keyword rỗng thì trả toàn bộ. */
    List<Exercise> search(String keyword);

    Exercise findById(Long id);

    Exercise create(Exercise entity);

    Exercise update(Long id, Exercise entity);

    void deleteById(Long id);
}
