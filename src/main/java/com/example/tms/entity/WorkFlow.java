package com.example.tms.entity;
import java.util.*;
import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name = "workflow")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder

public class WorkFlow {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique=true)
    private String workFlowName;
    @Column(length = 5000)
    private String workFlowDescription;

    @OneToMany(mappedBy = "workFlow",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<WorkFlowTransaction > transaction=new ArrayList<>();
}
