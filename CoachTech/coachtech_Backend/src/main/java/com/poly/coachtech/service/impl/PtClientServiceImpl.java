package com.poly.coachtech.service.impl;

import com.poly.coachtech.dto.PtClientResponse;
import com.poly.coachtech.dto.PtClientUpdateRequest;
import com.poly.coachtech.entity.ClientProfile;
import com.poly.coachtech.entity.PtClient;
import com.poly.coachtech.entity.User;
import com.poly.coachtech.repository.ClientProfileRepository;
import com.poly.coachtech.repository.PtClientRepository;
import com.poly.coachtech.repository.UserRepository;
import com.poly.coachtech.service.PtClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PtClientServiceImpl implements PtClientService {

    private static final List<String> VALID_STATUSES = List.of("ACTIVE", "COMPLETED", "CANCELLED");

    private final PtClientRepository ptClientRepository;
    private final UserRepository userRepository;
    private final ClientProfileRepository clientProfileRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PtClientResponse> findByPt(String ptEmail) {
        return ptClientRepository.findByPtEmail(ptEmail).stream().map(this::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PtClientResponse> findByClient(String clientEmail) {
        return ptClientRepository.findByClientEmail(clientEmail).stream().map(this::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public PtClientResponse findById(Long id) {
        return toResponse(getEntity(id));
    }

    @Override
    public PtClientResponse update(Long id, PtClientUpdateRequest request) {
        PtClient entity = getEntity(id);

        if (request.getStatus() != null) {
            String s = request.getStatus().toUpperCase();
            if (!VALID_STATUSES.contains(s)) {
                throw new RuntimeException("Trạng thái không hợp lệ (ACTIVE/COMPLETED/CANCELLED)");
            }
            entity.setStatus(s);
        }
        if (request.getPtNotes() != null) {
            entity.setPtNotes(request.getPtNotes());
        }
        return toResponse(ptClientRepository.save(entity));
    }

    @Override
    public void delete(Long id) {
        ptClientRepository.delete(getEntity(id));
    }

    // ================= Helpers =================

    private PtClient getEntity(Long id) {
        return ptClientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy học viên với id: " + id));
    }

    private PtClientResponse toResponse(PtClient pc) {
        User user = userRepository.findByEmail(pc.getClientEmail()).orElse(null);
        ClientProfile profile = clientProfileRepository.findByUserEmail(pc.getClientEmail()).orElse(null);

        return PtClientResponse.builder()
                .id(pc.getId())
                .ptEmail(pc.getPtEmail())
                .clientEmail(pc.getClientEmail())
                .clientFullName(user != null ? user.getFullName() : null)
                .phone(user != null ? user.getPhone() : null)
                .gender(profile != null ? profile.getGender() : null)
                .heightCm(profile != null ? profile.getHeightCm() : null)
                .weightKg(profile != null ? profile.getWeightKg() : null)
                .goal(profile != null ? profile.getGoal() : null)
                .injuryHistory(profile != null ? profile.getInjuryHistory() : null)
                .ptNotes(pc.getPtNotes())
                .status(pc.getStatus())
                .requestId(pc.getRequestId())
                .build();
    }
}
