package com.poly.coachtech.service;

import com.poly.coachtech.dto.CourseRequestCreate;
import com.poly.coachtech.entity.CourseRequest;

import java.util.List;

/**
 * UC-11 (client gửi yêu cầu) và UC-14 (PT duyệt / từ chối).
 */
public interface CourseRequestService {

    CourseRequest create(CourseRequestCreate request);

    List<CourseRequest> findByClient(String clientEmail);

    List<CourseRequest> findByPt(String ptEmail, String status);

    /** Duyệt (APPROVED) hoặc từ chối (REJECTED). Duyệt sẽ tự tạo PtClient nếu chưa có. */
    CourseRequest updateStatus(Long id, String status, String actorEmail);
}
