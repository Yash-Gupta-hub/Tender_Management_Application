package com.tcs.tendermanagementapplication.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtility {


    @Value("${jwt.secret}")
    public String SECRET_KEY;

    @Value("${jwt.expiration}")
    public Long EXPIRY_TIME;

    private SecretKey getKey() {
        byte[] decoded = Decoders.BASE64.decode(SECRET_KEY);

        if (decoded.length < 32) {
            throw new IllegalArgumentException("Secret key must be at least 32 bytes (256 bits) for HS256");
        }

        return Keys.hmacShaKeyFor(decoded);
    }


    public String generateToken(UserDetails user){
        return Jwts.builder().subject(user.getUsername())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + EXPIRY_TIME))
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }

    public Claims extractClaims(String token){

        return Jwts.parser().setSigningKey(SECRET_KEY).build().parseClaimsJws(token).getBody();


    }


    public String extractUsername(String token){

        return extractClaims(token).getSubject();
    }

    public  Date extractExpiry(String token){

        return extractClaims(token)
                .getExpiration();
    }

    public boolean validateToken(String token, UserDetails user){

        String username = extractUsername(token);
        Date expiry = extractExpiry(token);
        return username.equals(user.getUsername()) && expiry.after(new Date(System.currentTimeMillis()));

    }

    public String getUserFromContext(){
        return SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString();
    }

}
