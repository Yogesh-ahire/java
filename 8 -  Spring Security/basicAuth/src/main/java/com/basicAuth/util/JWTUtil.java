package com.basicAuth.util;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
@Component
public class JWTUtil {
    private final String SECRET = "my-very-very-secrete-token-3#xyz-do-not-share";
    private final SecretKey secretKey = Keys.hmacShaKeyFor(SECRET.getBytes());
    private final Long EXPIRATION_TIME = 1000 * 60 * 60l;
        public String generateToken(String username) {
           return  Jwts.builder()
                    .setSubject(username)
                    .issuedAt(new Date())
                    .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                    .signWith(secretKey,  SignatureAlgorithm.HS256)
                    .compact();
        }
        public String extractUsername(String token) {
            return extractJwtClaim(token).getSubject();
        }
        public boolean isTokenExpired(String token) {
            return extractJwtClaim(token).getExpiration().before(new Date());
        }
        public Claims extractJwtClaim(String token) {
           return Jwts.parser()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        }
        public boolean validateToken(String username, UserDetails userDetails, String token){
            return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
        }
}
