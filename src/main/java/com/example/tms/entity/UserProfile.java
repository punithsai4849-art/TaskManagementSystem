package com.example.tms.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

import lombok.*;


@Entity
@Table(name="UserProfile")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class UserProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(unique = true,nullable = false)
    private String userEmail;
    @Column(nullable = false)
    private String name;
    private String designation;
    private String department;
    private String organizationTeam;

    private LocalDateTime createdAt;
    private boolean active;


}
