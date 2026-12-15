package com.poly.coachtech.controller;

import com.poly.coachtech.dto.ApiResponse;
import com.poly.coachtech.entity.Exercise;
import com.poly.coachtech.service.ExerciseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * UC-19: Quản lý kho bài tập chung (Admin CRUD).
 */
@RestController
@RequestMapping("/api/exercises")
@RequiredArgsConstructor
public class ExerciseAPI {

    private final ExerciseService exerciseService;

    /** UC-07: danh sách bài tập, lọc theo keyword / muscleGroup / equipment. */
    @GetMapping
    public ResponseEntity<ApiResponse<List<Exercise>>> findAll(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String muscleGroup,
            @RequestParam(required = false) String equipment) {
        return ResponseEntity.ok(ApiResponse.ok("Lấy danh sách bài tập thành công",
                exerciseService.search(keyword, muscleGroup, equipment)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Exercise>> findById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("Lấy chi tiết bài tập thành công",
                exerciseService.findById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Exercise>> create(@RequestBody Exercise dto) {
        Exercise created = exerciseService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Thêm bài tập thành công", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Exercise>> update(@PathVariable Long id,
                                                        @RequestBody Exercise dto) {
        return ResponseEntity.ok(ApiResponse.ok("Cập nhật bài tập thành công",
                exerciseService.update(id, dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteById(@PathVariable Long id) {
        exerciseService.deleteById(id);
        return ResponseEntity.ok(ApiResponse.ok());
    }
}
