package com.example.tms.repository;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tms.Enum.IssueStatus;
import com.example.tms.entity.*;

public interface IssueRepository extends JpaRepository<Issue,Long> {
    Optional<Issue>findById(Long id);
    List<Issue>findByAssigneEmail(String assigneEmail);
    List<Issue>findByIssueStatus(IssueStatus status);
    List<Issue>findBySprintId(Long sprintId);
}
