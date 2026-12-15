package com.poly.coachtech.security;

import com.poly.coachtech.entity.PtClient;
import com.poly.coachtech.exception.ForbiddenException;
import com.poly.coachtech.repository.PtClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Kiểm tra quyền sở hữu/nghiệp vụ dùng chung ở tầng Controller.
 * Người dùng lấy từ JWT (Authentication), không tin tham số email do client gửi lên.
 */
@Component
@RequiredArgsConstructor
public class AccessGuard {

    private final PtClientRepository ptClientRepository;

    public boolean isAdmin(String role) {
        return "ADMIN".equals(role);
    }

    /** Chỉ chính chủ (hoặc Admin) được xem dữ liệu của email này. */
    public void requireSelfOrAdmin(String email, String actorEmail, String role) {
        if (!isAdmin(role) && !email.equalsIgnoreCase(actorEmail)) {
            throw new ForbiddenException("Bạn không có quyền truy cập dữ liệu của người dùng khác (403)");
        }
    }

    /**
     * PT được xem dữ liệu của học viên mình quản lý; còn lại phải là chính chủ hoặc Admin.
     */
    public void requireSelfAdminOrManaged(String email, String actorEmail, String role) {
        if (isAdmin(role) || email.equalsIgnoreCase(actorEmail)) {
            return;
        }
        boolean managed = "PT".equals(role) && ptClientRepository.findByPtEmail(actorEmail).stream()
                .anyMatch(pc -> pc.getClientEmail().equalsIgnoreCase(email)
                        && "ACTIVE".equals(pc.getStatus()));
        if (!managed) {
            throw new ForbiddenException("Bạn không có quyền truy cập dữ liệu của người dùng khác (403)");
        }
    }

    /** Chỉ PT sở hữu bản ghi (hoặc Admin) mới được sửa/xóa. */
    public void requirePtOwner(String ptEmailOfRecord, String actorEmail, String role) {
        if (!isAdmin(role) && !ptEmailOfRecord.equalsIgnoreCase(actorEmail)) {
            throw new ForbiddenException("Bạn không có quyền thao tác dữ liệu của PT khác (403)");
        }
    }

    /** Dùng nội bộ: kiểm tra quan hệ học viên ACTIVE. */
    public boolean isActiveStudentOf(String ptEmail, String clientEmail) {
        return ptClientRepository.findByPtEmail(ptEmail).stream()
                .anyMatch(pc -> pc.getClientEmail().equalsIgnoreCase(clientEmail)
                        && "ACTIVE".equals(pc.getStatus()));
    }

    /** Dùng nội bộ: lấy bản ghi PtClient theo id (ném 400 nếu không có). */
    public PtClient getPtClient(Long id) {
        return ptClientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy học viên với id: " + id));
    }
}
