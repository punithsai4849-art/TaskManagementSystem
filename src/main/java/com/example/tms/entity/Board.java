package com.example.tms.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;

import java.time.LocalDateTime;

import com.example.tms.Enum.BoardType;
import java.util.*;
import jakarta.persistence.*;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Board")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder

public class Board {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String projectKey;
    @Enumerated(EnumType.STRING)
    private BoardType boardType;

    private LocalDateTime createdAt=LocalDateTime.now();

    @OneToMany(mappedBy = "board",cascade = CascadeType.ALL,orphanRemoval = true)
    @OrderBy(position)
    List<BoardColumn>column=new ArrayList<>();

    



    
}
