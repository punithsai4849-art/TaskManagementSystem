package com.example.tms.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.tms.entity.*;
@Repository
public interface BoardColumnRepository extends JpaRepository<BoardColumn,Long>{
    Optional<BoardColumn>findByBoardIdOrderByPosition(Long boardId);
}
