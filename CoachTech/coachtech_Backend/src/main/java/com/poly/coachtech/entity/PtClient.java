// package com.poly.coachtech.entity;


// import jakarta.persistence.*;
// import lombok.*;

// @Entity
// @Table(name = "pt_clients")
// @Getter
// @Setter
// @NoArgsConstructor
// @AllArgsConstructor
// @Builder
// public class PtClient {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "pt_id", nullable = false)
//     @ToString.Exclude
//     @EqualsAndHashCode.Exclude
//     private User pt;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "client_id", nullable = false)
//     @ToString.Exclude
//     @EqualsAndHashCode.Exclude
//     private User client;

//     @OneToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "request_id", nullable = false, unique = true)
//     @ToString.Exclude
//     @EqualsAndHashCode.Exclude
//     private CourseRequest request;

//     @Column(name = "pt_notes", columnDefinition = "NVARCHAR(MAX)")
//     private String ptNotes;

//     @Column(name = "status", length = 20, nullable = false)
//     private String status; // ACTIVE, COMPLETED, CANCELLED
// }
