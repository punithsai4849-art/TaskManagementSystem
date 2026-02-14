package com.example.tms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.tms.entity.WorkFlowTransaction;

@Repository
public interface WorkFlowTransactionRepository extends JpaRepository<WorkFlowTransaction,Long>{
    List<WorkFlowTransaction>findByWorkFlowId(Long workFlowId);
    List<WorkFlowTransaction> findByWorkIdFromStatus(Long workFlowId,String fromStatus);

}
