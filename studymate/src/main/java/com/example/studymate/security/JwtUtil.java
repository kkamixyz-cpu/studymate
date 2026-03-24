package com.example.studymate.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Date;

public class JwtUtil {

    private static final String SECRET = "THIS_IS_A_VERY_SECRET_KEY_CHANGE_IT_1234567890";

    private static final Key KEY = Keys.hmacShaKeyFor(SECRET.getBytes());

    private static final long EXP = 1000 * 60 * 60; // 一時間

    public static String generateToken(String username) {
        Date now = new Date();
        Date exp = new Date(now.getTime() + EXP);

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(now)
                .setExpiration(exp)
                .signWith(KEY, SignatureAlgorithm.HS256)
                .compact();
    }

    public static String validateToken(String token) {

        Claims claims = Jwts.parserBuilder()
                .setSigningKey(KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject();

    }
}
