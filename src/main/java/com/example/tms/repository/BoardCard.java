package com.example.tms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public interface BoardCard extends JpaRepository<BoardCard,Long>{
    List<BoardCard>findByBoardIdAndColumnOrderByPosition(Long boardId,Long columnId);
    Long CountByBoardIdAndColumnId(Long boardId,Long columnId);
    Optional<BoardCard>findByIssueId(Long issueId);
}
