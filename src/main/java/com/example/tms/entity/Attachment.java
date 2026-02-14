package com.example.tms.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "attachment")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Attachment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long issueId;
    private String fileName;
    private String contentType;
    private Long fileSize;
    private String storagePath;
    private String cloudId;
    private String uploadedBy;
}
