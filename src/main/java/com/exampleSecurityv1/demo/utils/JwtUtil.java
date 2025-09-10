package com.exampleSecurityv1.demo.utils;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.stream.Collectors;

@Component
public class JwtUtil {
    private final SecretKey secretKey= Keys.secretKeyFor(SignatureAlgorithm.HS256);

    private final long expiration= 1000*30; //30 segundos
    //private  final long expiration= 1000*60*60; //1 hora



    public String generateToken(UserDetails userDetails){
        String Scope = userDetails.getAuthorities().stream()
                .map(auth -> auth.getAuthority().replace("ROLE_", "").toLowerCase())
                .collect(Collectors.joining(" "));



        return Jwts.builder()
                .setSubject(userDetails.getUsername())
                .claim("roles", userDetails.getAuthorities())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+expiration))
                .signWith(secretKey)
                .compact();
    }
    public SecretKey getSecretKey(){
        return secretKey;
    }
}
