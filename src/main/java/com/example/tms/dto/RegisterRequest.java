package com.example.tms.dto;

import com.example.tms.Enum.Role;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class RegisterRequest {
    private String username;
    private String userofficialmail;
    private String password;
    private Role role;
}
