package com.shanzhu.dormitory.utils;

import io.jsonwebtoken.*;
import java.util.Date;

public class JwtUtils {

    private static final String SECRET = "shanzhu-secret-key";
    private static final long EXPIRE = 1000 * 60 * 60 * 24;

    public static String generateToken(String username, String identity) {
        return Jwts.builder()
                .setSubject(username)
                .claim("identity", identity)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRE))
                .signWith(SignatureAlgorithm.HS256, SECRET)
                .compact();
    }

    public static Claims parseToken(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET)
                .parseClaimsJws(token)
                .getBody();
    }
}