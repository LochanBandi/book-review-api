package com.example.bookreview.Config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {

    private String secretKey = "makeYourSecurityKeyLongEnough1234567890";

    public String generateToken(String email) {
        String jws = String.valueOf(Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 3600000))
                .signWith(Keys.hmacShaKeyFor(secretKey.getBytes()))
                .compact());
        return jws;

    }

    public Boolean  validateToken(String token) {
       try { Jwts.parser()
                    .verifyWith(Keys.hmacShaKeyFor(secretKey.getBytes()))
                    .build()
                    .parseSignedClaims(token);

           return true;
       }
       catch (Exception e) {
            return false;
        }
    }


}
