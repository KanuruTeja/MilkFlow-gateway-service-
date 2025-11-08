package com.milkflow.gateway_service.util;


import io.jsonwebtoken.*;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {

    private static final String SECRET = "mySecretKey"; // same as AuthService secret

    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(SECRET.getBytes()).build().parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            System.out.println(" Invalid JWT: " + e.getMessage());
            return false;
        }
    }
}
