package com.Ecom.ShoppingSite.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class JwtUtil {

    private static final String SECRET_KEY_ID = "b4eLDM7pXGq8WqU+V9dFbV8sA7M0G2Yp6YVd/8rY0swbO3vqK3tHn/TlPr4xg8uV";
    private static final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(SECRET_KEY_ID.getBytes());
    private static final long EXPIRATION_TIME = TimeUnit.HOURS.toMillis(2);

    public static String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SECRET_KEY, SignatureAlgorithm.HS256)
                .compact();
    }

    public static boolean isTokenExpired(String token) {
        return extractClaims(token).getExpiration().before(new Date());
    }

    public static String extractUsername(String token) {
        return extractClaims(token).getSubject();
    }

    private static Claims extractClaims(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody();
    }

}
