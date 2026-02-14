package com.example.tms.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.tms.dto.UserProfileDto;
import com.example.tms.repository.UserAuthenticateRepository;
import com.example.tms.repository.UserProfileRepository;
import com.example.tms.entity.*;
import com.example.tms.Enum.*;
import lombok.RequiredArgsConstructor;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserProfileService {
    @Autowired
    private UserProfileRepository userprofilerep;

    @Autowired
    private UserAuthenticateRepository userRepo;

    public  UserProfileDto updateuserprofile(UserProfileDto u){
        UserProfile profile=userprofilerep.findByUserEmail(u.userOfficialemail).orElseThrow(()-> new RuntimeException("USer not found"));
        UserProfile pr =new UserProfile();
        pr.setName(u.getUsername());
        pr.setUserEmail(u.getUserOfficialemail());
        pr.setDepartment(u.getDepartment());
        pr.setOrganizationTeam(u.getOrganization());
        pr.setCreatedAt(LocalDateTime.now());
        pr.setActive(true);
        userprofilerep.save(pr);
        return toDTO(pr);
    }

    public List<UserProfileDto>getAllUserProfile(){
        return userprofilerep.findAll().stream().map(this:: toDTO).collect(Collectors.toList());
    }
    public UserProfileDto getProfileByEmail(String userofficialemail){
        UserProfile user=userprofilerep.findByUserEmail(userofficialemail).orElseThrow(()-> new RuntimeException("User not found"));

        return toDTO(user);
    }

    public List<UserProfileDto>getUserByDepartment(String department){
        return userprofilerep.findUserByDepartment(department).stream().map(this:: toDTO).collect(Collectors.toList());
    }
    public List<UserProfileDto>getUserByDesignation(String designation){
        return userprofilerep.findUserByDesignation(designation).stream().map(this:: toDTO).collect(Collectors.toList());
    }
    public UserAuthenticate uploadRole(Long id,Role role){
        UserAuthenticate user=userRepo.findById(id).orElseThrow(()-> new RuntimeException("Id not found"));
        user.setRole(role);
        return userRepo.save(user);
    }

    private UserProfileDto toDTO(UserProfile user){
        UserProfileDto dto=new UserProfileDto();
        dto.setUsername(user.getName());
        dto.setUserOfficialemail(user.getUserEmail());
        dto.setDepartment(user.getDepartment());
        dto.setOrganization(user.getOrganizationTeam());
        dto.setActive(user.isActive());
        dto.setCreatedAt(LocalDateTime.now());

        return dto;
    }


    
}
