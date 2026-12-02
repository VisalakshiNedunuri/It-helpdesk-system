
package com.helpdesk.ithelpdesk.auth;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    private final SecretKey secretKey;

    public JwtService(@Value("${jwt.secret}") String secret) {
        this.secretKey = Keys.hmacShaKeyFor(
            Decoders.BASE64.decode(secret)
        );
    }

    public String generateToken(String email) {
        long currentTime = System.currentTimeMillis();

        return Jwts.builder()
            .subject(email)
            .issuedAt(new Date(currentTime))
            .expiration(new Date(currentTime + 3600000))
            .signWith(secretKey)
            .compact();
    }
}
