package com.example.tms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

import com.example.tms.Enum.Role;
import com.example.tms.entity.WorkFlow;
import com.example.tms.entity.WorkFlowTransaction;
import com.example.tms.repository.WorkFlowRepository;
import com.example.tms.repository.WorkFlowTransactionRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WorkFlowService {
    @Autowired
    private WorkFlowRepository workFlowRepo;
    @Autowired
    private WorkFlowTransactionRepository workFlowTransactionRepo;

    @Transactional
    public WorkFlow createWorkFlow(WorkFlow wf){
        for(WorkFlowTransaction trans:wf.getTransaction())
            trans.setWorkFlow(wf);
        return workFlowRepo.save(wf);
    }

    public List<WorkFlow> listAll(){
        return workFlowRepo.findAll();
    }

    public WorkFlow getById(Long Id){
        return workFlowRepo.getById(Id);
    }

    @Transactional
    public WorkFlow updateWorkFlowStatus(Long id,WorkFlow updated){
        WorkFlow wf=getById(id);
        wf.setWorkFlowName(updated.getWorkFlowName());
        wf.setWorkFlowDescription(updated.getWorkFlowDescription());
        wf.getTransaction().clear();
        if(updated.getTransaction()!=null){
            for(WorkFlowTransaction trans:updated.getTransaction()){
                trans.setWorkFlow(wf);
                wf.getTransaction().add(trans);
            }
        }
        return workFlowRepo.save(wf);
    }

    public void deleteWorkFlow(Long id){
         workFlowRepo.deleteById(id);
    }
    public List<WorkFlowTransaction> allowedTransactions(Long id,String fromStatus){
        return workFlowTransactionRepo.findByWorkIdFromStatus(id, fromStatus);
    }

    public Optional<WorkFlow> findByWorkflowName(String workflowname){
        return workFlowRepo.findByTransactionName(workflowname);
    }

    public Boolean isTransactionAllowed(Long workflowid,String fromStatus,String toStatus,Set<Role>userrole){
        List<WorkFlowTransaction> workflowtrans=workFlowTransactionRepo.findByWorkIdFromStatus(workflowid, fromStatus);

        for(WorkFlowTransaction trans:workflowtrans){
            if(trans.getToStatus().equals(toStatus)){
                String allowed=trans.getAllowedRole();
                if(allowed==null||allowed.isEmpty()){
                    return true;
                }
                Set<String> allow=Arrays.stream(allowed.split(",")).map(String::trim).collect(Collectors.toSet());

                for(Role r:userrole){
                    if(allow.contains(r.name())){
                        return true;
                    }
                }
                return false;
            }
            
        
        }
        return false;
        

    }
    
}
