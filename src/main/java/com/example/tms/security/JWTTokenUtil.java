package com.example.tms.security;

import java.security.Key;

import org.springframework.stereotype.Component;

import com.example.tms.entity.UserAuthenticate;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.util.*;

@Component
public class JWTTokenUtil {
    private final Key key;
    private final long expiretoken=1000L*60*60*24;

    public JWTTokenUtil(){
        String secret=System.getenv("JWT_SECRET");
        if(secret==null||secret.isEmpty()){
            secret="4dkj39snd93kdls02ms9xkq02mckd93kdls03mfs9dkdie93kfmsm3kdsf9dk3ls";
        }
        key=Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String generateToken(UserAuthenticate user){
        Date now=new Date();
        Date expiry=new Date(now.getTime()+expiretoken);

        return Jwts.builder().setSubject(user.getUserofficialmail()).setIssuedAt(now).setExpiration(expiry).signWith(key,SignatureAlgorithm.HS256).compact();
    }

    public boolean validToken(String token){
        try{
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return true;
        }
        catch(JwtException e){
            return false;
        }
    }

    public String extractUserEmail(String token){
        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody().getSubject();
    }
}
