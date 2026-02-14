package com.example.tms.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder

public class AuthResponse {
    public String token;
    public String message;

    public AuthResponse(){}
    public AuthResponse(String token,String message){
        this.token=token;
        this.message=message;
    }
    
}
