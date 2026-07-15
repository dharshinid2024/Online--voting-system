package com.college.voting.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Base64;
import java.util.Date;

@Component
public class JwtUtil {

    // Fixed secret — never changes between restarts
    private static final String SECRET_STRING =
            "voting-app-secret-key-college-2024-secure-enough-for-hs256";

    private static final Key SECRET =
            Keys.hmacShaKeyFor(SECRET_STRING.getBytes());

    // Token valid for 8 hours
    private static final long EXPIRY_MS = 8 * 60 * 60 * 1000L;

    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRY_MS))
                .signWith(SECRET, SignatureAlgorithm.HS256)
                .compact();
    }

    public String validateToken(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(SECRET)
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject();
    }
}