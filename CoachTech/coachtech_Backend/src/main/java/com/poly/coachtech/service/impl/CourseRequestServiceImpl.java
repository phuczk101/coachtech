package com.poly.coachtech.service.impl;

import com.poly.coachtech.dto.CourseRequestCreate;
import com.poly.coachtech.entity.CourseRequest;
import com.poly.coachtech.entity.PtClient;
import com.poly.coachtech.entity.User;
import com.poly.coachtech.repository.CourseRequestRepository;
import com.poly.coachtech.repository.PtClientRepository;
import com.poly.coachtech.repository.UserRepository;
import com.poly.coachtech.service.CourseRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CourseRequestServiceImpl implements CourseRequestService {

    private static final List<String> VALID_STATUSES = List.of("PENDING", "APPROVED", "REJECTED");

    private final CourseRequestRepository requestRepository;
    private final PtClientRepository ptClientRepository;
    private final UserRepository userRepository;

    @Override
    public CourseRequest create(CourseRequestCreate request) {
        User client = userRepository.findByEmail(request.getClientEmail())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy client: " + request.getClientEmail()));
        User pt = userRepository.findByEmail(request.getPtEmail())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy PT: " + request.getPtEmail()));

        if (!"PT".equalsIgnoreCase(pt.getRole())) {
            throw new RuntimeException("Người nhận yêu cầu không phải PT");
        }
        if (client.getEmail().equalsIgnoreCase(pt.getEmail())) {
            throw new RuntimeException("Không thể gửi yêu cầu cho chính mình");
        }

        CourseRequest entity = CourseRequest.builder()
                .clientEmail(client.getEmail())
                .ptEmail(pt.getEmail())
                .message(request.getMessage())
                .status("PENDING")
                .build();
        return requestRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseRequest> findByClient(String clientEmail) {
        return requestRepository.findByClientEmailOrderByIdDesc(clientEmail);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseRequest> findByPt(String ptEmail, String status) {
        if (status == null || status.isBlank()) {
            return requestRepository.findByPtEmailOrderByIdDesc(ptEmail);
        }
        return requestRepository.findByPtEmailAndStatusOrderByIdDesc(ptEmail, status.toUpperCase());
    }

    @Override
    public CourseRequest updateStatus(Long id, String status, String actorEmail) {
        CourseRequest request = requestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy yêu cầu với id: " + id));

        // UC-14: chỉ PT nhận yêu cầu mới được duyệt / từ chối
        if (actorEmail == null || !actorEmail.equalsIgnoreCase(request.getPtEmail())) {
            throw new com.poly.coachtech.exception.ForbiddenException(
                    "Bạn không có quyền xử lý yêu cầu của PT khác (403)");
        }

        String s = status == null ? "" : status.toUpperCase();
        if (!VALID_STATUSES.contains(s)) {
            throw new RuntimeException("Trạng thái không hợp lệ (PENDING/APPROVED/REJECTED)");
        }
        if (request.getStatus().equals(s)) {
            throw new RuntimeException("Yêu cầu đã ở trạng thái " + s);
        }

        request.setStatus(s);
        requestRepository.save(request);

        // UC-15: chỉ thêm học viên khi yêu cầu đã APPROVED
        if ("APPROVED".equals(s) && ptClientRepository.findByRequestId(request.getId()).isEmpty()) {
            ptClientRepository.save(PtClient.builder()
                    .ptEmail(request.getPtEmail())
                    .clientEmail(request.getClientEmail())
                    .requestId(request.getId())
                    .status("ACTIVE")
                    .build());
        }
        return request;
    }
}
