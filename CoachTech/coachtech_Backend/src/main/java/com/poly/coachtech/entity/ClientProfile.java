package com.poly.coachtech.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "client_profiles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientProfile {
    @Id
    @Column(name = "user_email")
    private String userEmail;

    @Column(name = "gender")
    private String gender;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "height_cm")
    private BigDecimal heightCm;

    @Column(name = "weight_kg")
    private BigDecimal weightKg;

    @Column(name = "goal")
    private String goal;

    @Column(name = "injury_history")
    private String injuryHistory;

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_email", referencedColumnName = "email")
    private User user;
}
