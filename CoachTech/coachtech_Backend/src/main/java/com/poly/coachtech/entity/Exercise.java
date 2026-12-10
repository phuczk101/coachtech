package com.poly.coachtech.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "exercises")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Exercise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
     String name;
     String muscleGroup;
     String synergistMuscles;
     String equipment;
     String instructions;
     String injuryWarnings;
     String mediaUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @JsonIgnore // tránh lỗi serialize Hibernate proxy khi trả JSON
     User createdBy;
}