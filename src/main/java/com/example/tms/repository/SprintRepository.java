package com.example.tms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tms.Enum.IssueStatus;
import com.example.tms.entity.Issue;

public interface SprintRepository extends JpaRepository<Issue,Long>{
    Optional<Issue>findByIssueKey(String IssueKey);
    List<Issue>findByAssigneEmail(String assigneEmail);
    List<Issue>findBySprintId(Long sprintId);
    List<Issue>findByIssueStatus(IssueStatus issueStatus);
}
