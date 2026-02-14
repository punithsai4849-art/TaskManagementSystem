package com.example.tms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;
import com.example.tms.entity.WorkFlow;

@Repository
public interface WorkFlowRepository extends JpaRepository<WorkFlow,Long>{
    Optional<WorkFlow>findByTransactionName(String transactionName);
    Optional<WorkFlow>findByWorkFlowName(String workflowname);
    
}
