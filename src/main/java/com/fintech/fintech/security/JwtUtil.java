package com.fintech.fintech.security;


import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Base64;
import java.util.Date;

@Service
public class JwtUtil {
    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expirationMs}")
    private long expirationMs;

    public Key getKey(){
        byte[] secretBytes = Base64.getDecoder().decode(this.secret);
        return Keys.hmacShaKeyFor(secretBytes);
    }
    public String generateToken(String phone){
        return Jwts.builder()
                .signWith(getKey())
                .setSubject(phone)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + this.expirationMs))
                .compact();
    }
    public String extractPhone(String token){
        return Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
    public boolean validateTokenExpiration(String token){
        return Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getExpiration()
                .before(new Date());
    }
    public boolean validateToken(String token, String phone){
        return extractPhone(token).equals(phone) && validateTokenExpiration(token);
    }
}
