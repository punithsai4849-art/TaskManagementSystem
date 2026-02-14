package com.example.tms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.tms.entity.*;
import java.util.*;

@Repository
public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {

    Optional<UserProfile> findByUserEmail(String userEmail);

    List<UserProfile> findUserByDesignation(String designation);
    List<UserProfile> findUserByDepartment(String department);
}

