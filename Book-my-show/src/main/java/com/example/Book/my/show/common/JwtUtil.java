package com.example.Book.my.show.common;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Date;

public class JwtUtil {

    // 🔐 Secret key (minimum 32 characters)
    private static final String SECRET = "mysecretkeymysecretkeymysecretkey12";

    private static final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

    // ✅ Generate JWT Token
    public static String generateToken(String username) {

        return Jwts.builder()
                .subject(username)   // user data
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour
                .signWith(key)
                .compact();
    }
}
