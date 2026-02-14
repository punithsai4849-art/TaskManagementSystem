package com.example.tms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.tms.entity.WorkFlow;
import com.example.tms.entity.WorkFlowTransaction;
import com.example.tms.service.WorkFlowService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class WorkFlowController {
    @Autowired
    private WorkFlowService workFlowService;

    @PostMapping("/create")
    public ResponseEntity<WorkFlow> create(@RequestBody WorkFlow wf){
        return ResponseEntity.ok(workFlowService.createWorkFlow(wf));
    }
    @GetMapping("/list")
    public ResponseEntity<List<WorkFlow>> allList(){
        return ResponseEntity.ok(workFlowService.listAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<WorkFlow> getId(@PathVariable Long id){
        return ResponseEntity.ok(workFlowService.getById(id));
    }
    @GetMapping("/update/{id}")
    public ResponseEntity<WorkFlow> update(@PathVariable Long id,@RequestBody WorkFlow wf){
        return ResponseEntity.ok(workFlowService.updateWorkFlowStatus(id, wf));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        workFlowService.deleteWorkFlow(id);
        return ResponseEntity.ok("Deleted successfully");
    }
    @GetMapping("/{id}/transactions/{fromStatus}")
    public ResponseEntity<List<WorkFlowTransaction>> allowed(@PathVariable Long id,@PathVariable String fromStatus){
        return ResponseEntity.ok(workFlowService.allowedTransactions(id, fromStatus));
    }
    @GetMapping("/{workflowname}")
    public ResponseEntity<WorkFlow>getByName(@PathVariable String workFlowName){
        return ResponseEntity.ok(workFlowService.findByWorkflowName(workFlowName));
    }
}
