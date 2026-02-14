package com.example.tms.dto;

import java.time.LocalDateTime;

import com.example.tms.Enum.IssuePriority;
import com.example.tms.Enum.IssueStatus;
import com.example.tms.Enum.IssueType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class IssueDto {
    private String issuekey;
    private String issueTitle;
    private String description;
    private IssueType issueType;
    private IssueStatus issueStatus;
    private IssuePriority issuePriority;
    private String assigneEmail;
    private String responderEmail;
    private Long epicId;
    private Long sprintId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime dueDate;

}
