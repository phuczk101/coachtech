package com.poly.coachtech.service;

import com.poly.coachtech.dto.PtClientResponse;
import com.poly.coachtech.dto.PtClientUpdateRequest;

import java.util.List;

/**
 * UC-15: PT quản lý học viên.
 */
public interface PtClientService {

    List<PtClientResponse> findByPt(String ptEmail);

    List<PtClientResponse> findByClient(String clientEmail);

    PtClientResponse findById(Long id);

    PtClientResponse update(Long id, PtClientUpdateRequest request);

    void delete(Long id);
}
