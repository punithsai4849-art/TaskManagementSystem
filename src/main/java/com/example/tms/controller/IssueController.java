package com.example.tms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.tms.Enum.IssueStatus;
import com.example.tms.dto.IssueDto;
import com.example.tms.entity.IssueComment;
import com.example.tms.service.IssueService;
import java.util.*;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/issues")
@RequiredArgsConstructor
public class IssueController {
    @Autowired
    IssueService issueService=new IssueService();
    @PostMapping("/create")
    public ResponseEntity<IssueDto>createIssue(@RequestBody IssueDto dto){
        return ResponseEntity.ok(issueService.createIssue(dto));
    }
    @GetMapping("/{id")
    public ResponseEntity<IssueDto>getIssueById(@PathVariable Long id){
        return ResponseEntity.ok(issueService.getById(id));
    }
    @PostMapping("/{id}/status")
    public ResponseEntity<IssueDto>updateStatus(@PathVariable Long id,@RequestParam IssueStatus status,@RequestParam String performBy){
        return ResponseEntity.ok(issueService.updateIssueStatus(id,status,performBy));
    }
    @PostMapping("/{id}/comments")
    public ResponseEntity<IssueComment>addComments(@PathVariable Long id,@RequestParam String author,@RequestParam String body){
        return ResponseEntity.ok(issueService.addComment(id, author, body));
    }
    @GetMapping("/search")
    public ResponseEntity<List<IssueDto>>search(@RequestParam Map<String,String>filter){
        return ResponseEntity.ok(issueService.search(filter));
    }
}
