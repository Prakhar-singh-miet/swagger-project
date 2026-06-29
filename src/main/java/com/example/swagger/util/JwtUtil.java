package com.example.swagger.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

      @Value("${jwt.secret}")
    private String secret;
      @Value("${jwt.expiration}")
    private Long expiration;

      private SecretKey getSigningKey()
      {
          return Keys.hmacShaKeyFor(secret.getBytes());
      }
      public String generateToken(String username)
      {
          return Jwts.builder()
                  .setSubject(username)
                  .setIssuedAt(new Date())
                  .setExpiration(new Date(System.currentTimeMillis()+expiration))
                  .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                  .compact();

      }
       public String extractUserName(String token)
       {
           return getClaims(token).getSubject();
       }
        public boolean isTokenExpired(String token)
        {
            return getClaims(token).getExpiration().before(new Date());
        }
        public boolean validateToken(String token,String username)
        {
       return username.equals(extractUserName(token))&&!isTokenExpired(token);
        }
        private Claims getClaims(String token)
        {
           return Jwts.parserBuilder()
                   .setSigningKey(getSigningKey())
                   .build()
                   .parseClaimsJwt(token)
                   .getBody();

        }
}
