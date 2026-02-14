package com.example.tms.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.tms.Enum.IssuePriority;
import com.example.tms.Enum.IssueStatus;
import com.example.tms.Enum.IssueType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="issues")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Issue {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true,nullable=false)
    private String issueKey;

    @Column(nullable=false)
    private String issueTitle;

    @Column(length=10000)
    private String description;

    @Enumerated(EnumType.STRING)
    private IssueType issuetype;

    @Enumerated(EnumType.STRING)
    private IssuePriority issuePriority;

    @Enumerated(EnumType.STRING)
    private IssueStatus issueStatus;

    private String assigneEmail;
    private String reporterEmail;

    private LocalDateTime createdAt=LocalDateTime.now();
    private LocalDateTime updatedAt=LocalDateTime.now();

    private LocalDateTime dueDate;
    private Long sprintId;
    private Long epicId;
}
