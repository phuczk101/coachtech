package com.poly.coachtech.repository;

import com.poly.coachtech.entity.PtClient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PtClientRepository extends JpaRepository<PtClient, Long> {

    List<PtClient> findByPtEmail(String ptEmail);

    List<PtClient> findByClientEmail(String clientEmail);

    Optional<PtClient> findByRequestId(Long requestId);
}
