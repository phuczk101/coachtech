// package com.poly.coachtech.entity;

// import jakarta.persistence.*;
// import lombok.*;
// import java.time.LocalDateTime;

// @Entity
// @Table(name = "course_requests")
// @Getter
// @Setter
// @NoArgsConstructor
// @AllArgsConstructor
// @Builder
// public class CourseRequest {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "client_id", nullable = false)
//     @ToString.Exclude
//     @EqualsAndHashCode.Exclude
//     private User client;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "pt_id", nullable = false)
//     @ToString.Exclude
//     @EqualsAndHashCode.Exclude
//     private User pt;

//     @Column(name = "message", columnDefinition = "NVARCHAR(MAX)")
//     private String message;

//     @Column(name = "status", length = 20, nullable = false)
//     private String status; // PENDING, APPROVED, REJECTED

//     @Column(name = "created_at", nullable = false, insertable = false, updatable = false)
//     private LocalDateTime createdAt;
// }
