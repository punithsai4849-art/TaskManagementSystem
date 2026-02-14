package com.example.tms.entity;

import org.hibernate.annotations.ManyToAny;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="Workflow_transactions",indexes = {@Index(name="idx_wf_from_to",columnList = "workFlowId,fromStatus,toStatus")})
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class WorkFlowTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch= FetchType.LAZY)
    @JoinColumn(name="workflow_id",nullable = false)
    private WorkFlow workFlow;

    private String fromStatus;
    private String toStatus;
    private String transactionName;
    private String allowedRole;
}
