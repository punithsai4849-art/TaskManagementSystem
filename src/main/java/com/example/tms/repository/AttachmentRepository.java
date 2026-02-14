package com.example.tms.repository;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.tms.entity.*;

public interface AttachmentRepository extends JpaRepository<Attachment,Long>{
    List<Attachment>findByIssueId(Long issueId);
    
}
