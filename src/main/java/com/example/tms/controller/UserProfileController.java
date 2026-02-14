package com.example.tms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.tms.dto.UserProfileDto;
import com.example.tms.service.UserProfileService;

import lombok.RequiredArgsConstructor;
import java.util.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/UserProfile")
public class UserProfileController {
    @Autowired
    private UserProfileService userprofileservice;

    @PutMapping("/{email}")
    public ResponseEntity<UserProfileDto>updateProfile(@RequestBody UserProfileDto dto){
        return ResponseEntity.ok(userprofileservice.updateuserprofile(dto));
    }
    @GetMapping("/{all}")
    public ResponseEntity<List<UserProfileDto>>getAllUsers(){
        return ResponseEntity.ok(userprofileservice.getAllUserProfile());
    }

    @GetMapping("/{email}")
    public ResponseEntity<UserProfileDto>getUserByEmail(@PathVariable String userOfficialEmail){
        return ResponseEntity.ok(userprofileservice.getProfileByEmail(userOfficialEmail));
    }
    @GetMapping("/{designation}")
    public ResponseEntity<List<UserProfileDto>>getUserByDesignation(@PathVariable String designation){
        return ResponseEntity.ok(userprofileservice.getUserByDesignation(designation));
    }
    @GetMapping("/{department}")
    public ResponseEntity<List<UserProfileDto>>getUserByDepartment(@PathVariable String department){
        return ResponseEntity.ok(userprofileservice.getUserByDesignation(department));
    }



}
