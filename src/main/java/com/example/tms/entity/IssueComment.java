package com.example.tms.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "issueComment")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class IssueComment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long ID;

    private long issueId;
    private String authorEmail;

    @Column(length = 10000)
    private String body;

    private LocalDateTime createdAt=LocalDateTime.now();


    
}
