package com.example.tms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tms.entity.Epic;

public interface EpicRepository extends JpaRepository<Epic,Long>{
    
}
