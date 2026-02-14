package com.example.tms.service;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.tms.entity.Board;
import com.example.tms.repository.BoardCard;
import com.example.tms.repository.BoardColumnRepository;
import com.example.tms.repository.BoardRepository;
import com.example.tms.repository.IssueRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BoardService {
    @Autowired
    private BoardRepository boardRepo;
    @Autowired
    private BoardColumnRepository boardColumnRepo;
    @Autowired
    private BoardCard boardCardRepo;
    @Autowired
    private IssueRepository issueRepo;

    public Board createBoard(Board board){
        return boardRepo.save(board);
    }

    public Optional<Board> findByBoardId(Long id){
        return boardRepo.findById(id);
    }

    public List<Board> getByColumns(Long boardId){
        return boardColumnRepo.findByBoardIdOrderByPosition(boardId);
    }

}
