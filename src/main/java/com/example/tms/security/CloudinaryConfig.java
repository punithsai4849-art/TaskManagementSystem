package com.example.tms.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.*;
import com.cloudinary.Cloudinary;

@Configuration
public class CloudinaryConfig {
    @Value("${Cloudinary.cloud_name}")
    private String cloud_name;   
    @Value("${Cloudinary.api_key}")
    private String api_key;
    @Value("${Cloudinary.api_secret}")
    private String api_secret;

    @Bean
    public Cloudinary cloudinary(){
        Map<String,Object> config=new HashMap<>();
        config.put("Cloud_name",cloud_name);
        config.put("api_key",api_key);
        config.put("api_secret",api_secret);
        return new Cloudinary(config);
    }
    
}
