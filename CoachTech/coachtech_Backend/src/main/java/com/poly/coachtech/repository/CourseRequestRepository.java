package com.poly.coachtech.repository;

import com.poly.coachtech.entity.CourseRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRequestRepository extends JpaRepository<CourseRequest, Long> {

    List<CourseRequest> findByClientEmailOrderByIdDesc(String clientEmail);

    List<CourseRequest> findByPtEmailOrderByIdDesc(String ptEmail);

    List<CourseRequest> findByPtEmailAndStatusOrderByIdDesc(String ptEmail, String status);
}
