package com.example.tms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tms.entity.Issue;
import com.example.tms.entity.IssueComment;

import java.util.*;

public interface IssueCommentRepository extends JpaRepository<IssueComment,Long>{
    List<IssueCommentRepository>findByIssueIdOrderByCreatedAt(Long IssueId);
}
