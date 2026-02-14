package com.example.tms.service;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.tms.dto.*;
import com.example.tms.dto.RegisterRequest;
import com.example.tms.entity.UserAuthenticate;
import com.example.tms.repository.*;
import com.example.tms.security.JWTTokenUtil;
import com.example.tms.Enum.Role;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserAuthenticateService {
    
    @Autowired
    private UserAuthenticateRepository userrepo;
    @Autowired
    private PasswordEncoder passwordEncode;
    @Autowired
    private JWTTokenUtil jwtutil;

    

    public void register(RegisterRequest req){
        if(userrepo.findByUserofficialmail(req.getUserofficialmail()).isPresent()){
            throw new RuntimeException("Profile Already Exists"+req.getUserofficialmail());
        }
        UserAuthenticate r=new UserAuthenticate();
        r.setUsername(req.getUsername());
        r.setUserofficialmail(req.getUserofficialmail());
        r.setPassword(passwordEncode.encode(req.getPassword()));
        r.setRole(req.getRole());
        userrepo.save(r);
    }

    public AuthResponse login(LoginRequest dto){
        UserAuthenticate user=userrepo.findByUserofficialmail(dto.getUserofficialmail()).orElseThrow(()->new RuntimeException("user not found"));
        if(!passwordEncode.matches(dto.getPassword(),user.getPassword())){
            throw new RuntimeException("invalid password");
        }
        String token=jwtutil.generateToken(user);
        return new AuthResponse(token,"token generated");
    }





}
