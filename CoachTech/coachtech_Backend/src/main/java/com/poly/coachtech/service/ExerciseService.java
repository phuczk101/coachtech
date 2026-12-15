package com.poly.coachtech.service;

import com.poly.coachtech.entity.Exercise;

import java.util.List;

/**
 * Service quản lý nghiệp vụ kho bài tập (UC-07, UC-08, UC-19).
 */
public interface ExerciseService {

    List<Exercise> findAll();

    /**
     * UC-07: tìm kiếm & lọc bài tập.
     * keyword: theo tên; muscleGroup: nhóm cơ; equipment: dụng cụ.
     * Tham số nào null/rỗng thì bỏ qua.
     */
    List<Exercise> search(String keyword, String muscleGroup, String equipment);

    Exercise findById(Long id);

    Exercise create(Exercise entity);

    Exercise update(Long id, Exercise entity);

    void deleteById(Long id);
}
