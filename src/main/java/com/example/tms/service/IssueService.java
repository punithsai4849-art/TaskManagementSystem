package com.example.tms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

import com.example.tms.Enum.IssuePriority;
import com.example.tms.Enum.IssueStatus;
import com.example.tms.dto.IssueDto;
import com.example.tms.entity.Issue;
import com.example.tms.entity.IssueComment;
import com.example.tms.repository.EpicRepository;
import com.example.tms.repository.IssueCommentRepository;
import com.example.tms.repository.IssueRepository;
import com.example.tms.repository.SprintRepository;

import jakarta.transaction.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class IssueService {
    @Autowired
    private IssueRepository issueRepo;
    @Autowired
    private IssueCommentRepository issueCommentRepo;
    @Autowired
    private SprintRepository sprintRepo;

    @Autowired
    private EpicRepository epicRepo;

    @Transactional
    public IssueDto createIssue(IssueDto dto){
        Issue issue=new Issue();
        issue.setIssueTitle(dto.getIssueTitle());
        issue.setIssuetype(dto.getIssueType());
        issue.setIssueKey("PROJECT"+issue.getId());
        issue.setAssigneEmail(dto.getAssigneEmail());
        issue.setReporterEmail(dto.getResponderEmail());
        issue.setCreatedAt(dto.getCreatedAt());
        issue.setDescription(dto.getDescription());
        issue.setIssuePriority(IssuePriority.LOW);
        issue.setIssueStatus(IssueStatus.OPEN);
        issue.setUpdatedAt(dto.getUpdatedAt());
        issue.setDueDate(dto.getDueDate());


        if(dto.getEpicId() != null){
            epicRepo.findById(dto.getEpicId()).orElseThrow(()-> new RuntimeException("Epic Not Found"));
            issue.setEpicId(dto.getEpicId());
        }
        if(dto.getSprintId() != null){
            sprintRepo.findById(dto.getSprintId()).orElseThrow(()-> new RuntimeException("Sprint not found"));
            issue.setSprintId(dto.getSprintId());
        }
        issueRepo.save(issue);

        return toDTO(issue);

    }
    private IssueDto toDTO(Issue issue){
        IssueDto dto=new IssueDto();
        dto.setIssueTitle(issue.getIssueTitle());
        dto.setDescription(issue.getDescription());
        dto.setCreatedAt(issue.getCreatedAt());
        dto.setIssuekey(issue.getIssueKey());
        dto.setIssuePriority(issue.getIssuePriority());
        dto.setIssueStatus(issue.getIssueStatus());
        dto.setIssueType(issue.getIssuetype());
        dto.setAssigneEmail(issue.getAssigneEmail());
        dto.setResponderEmail(issue.getReporterEmail());
        dto.setEpicId(issue.getEpicId());
        dto.setSprintId(issue.getSprintId());

        return dto;
    }

    public  IssueDto getById(Long id){
        Issue issue=issueRepo.findById(id).orElseThrow(()-> new RuntimeException("Issue not found"));
        return toDTO(issue);
    }

    @Transactional
    public IssueDto updateIssueStatus(Long id,IssueStatus status,String performBy){
        Issue issue=issueRepo.findById(id).orElseThrow(()-> new RuntimeException("Issue not found"));

        IssueStatus newStatus;
        try{
            newStatus=IssueStatus.valueOf(String.valueOf(status).toUpperCase().trim());
        }
        catch(Exception e){
            throw new RuntimeException("Invalid status"+status);
        }
        issue.setIssueStatus(newStatus);
        issueRepo.save(issue);
        IssueComment comment=new IssueComment();
        comment.setIssueId(id);
        comment.setAuthorEmail(performBy);
        comment.setBody("Status changed to"+status);
        return toDTO(issue);
    }
    @Transactional
    public IssueComment addComment(Long id,String authorEmail,String body){
        Issue issue=issueRepo.findById(id).orElseThrow(()-> new RuntimeException("Issue not found"));

        IssueComment comment=new IssueComment();
        comment.setIssueId(id);
        comment.setAuthorEmail(authorEmail);
        comment.setBody(body);
        return issueCommentRepo.save(comment);
    }

    public List<IssueDto> search(Map<String,String> filter){
        if(filter.containsKey("assigne")){
            return issueRepo.findByAssigneEmail(filter.get("assignee")).stream().map(this::toDTO).collect(Collectors.toList());
        }
        if(filter.containsKey("status")){
            String statusStr=filter.get("Status");
            IssueStatus status;
            try{
                status=IssueStatus.valueOf(statusStr.toLowerCase().trim());
            }
            catch(Exception e){
                throw new RuntimeException("Invalid status"+statusStr +"Allowed status"+Arrays.toString(IssueStatus.values()));
            }
            return issueRepo.findByIssueStatus(status).stream().map(this::toDTO).collect(Collectors.toList());
        }
        if(filter.containsKey("sprint")){
            Long sprintId=Long.valueOf(filter.get("sprint"));
            return issueRepo.findBySprintId(sprintId).stream().map(this::toDTO).collect(Collectors.toList());
        }

        return issueRepo.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }
    private String generatedKey(Long id){
        return "PROJECT"+id;
    }
}
