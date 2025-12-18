package com.myorganisation.userservice.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtils {
    public final String SECRET = "60b9b6519c5e92a63df9848bd3511ae650e3251dd8a39c0a25e5fbc5ff336061";
    public final SecretKey KEY = Keys.hmacShaKeyFor(SECRET.getBytes());
    public String generateToken(String username){
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()*1000*60*3))
                .signWith(KEY)
                .compact();
    }

    public String extractUsername(String token) {
        Claims body = Jwts.parser()
                .verifyWith(KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return body.getSubject();
    }

    public boolean isTokenExpired(String token, UserDetails userDetails) {
        Claims body = Jwts.parser()
                .verifyWith(KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return (userDetails.getUsername().equals(body.getSubject()) && body.getExpiration().after(new Date()));

    }
}
