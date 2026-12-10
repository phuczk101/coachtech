package com.poly.coachtech.repository;

import com.poly.coachtech.entity.ClientProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ClientProfileRepository extends JpaRepository<ClientProfile, String> {
    Optional<ClientProfile> findByUserEmail(String userEmail);
}
