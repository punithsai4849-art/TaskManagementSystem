package com.example.tms.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.*;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class UserProfileDto {
    public String username;
    public String userOfficialemail;
    public String department;
    public String organization;
    public boolean isActive;
    public LocalDateTime createdAt;

    
}
