package com.example.tms.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.tms.security.JwtAuthenticationFilter;
import org.springframework.security.web.authentication.*;

@Configuration
public class SecurityConfig {
    
    @Autowired
    private JWTTokenUtil jwtutil;
    

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        http.csrf().disable().authorizeHttpRequests(auth->auth.requestMatchers("/api/auth/**").authenticated().anyRequest().permitAll()).addFilterBefore(new JwtAuthenticationFilter(jwtutil), UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
    @Bean
    public PasswordEncoder passwordEncode(){
        return new BCryptPasswordEncoder();
    }



}
