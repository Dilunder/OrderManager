package org.example.assimetrics;

import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Service;

import java.security.PrivateKey;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@Service
public class JwtGenerator {
    private final PrivateKey privateKey;

    public JwtGenerator(PrivateKey privateKey) {
        this.privateKey = privateKey;
    }

    public String generateJwtToken(String username){
        Date date = Date.from(LocalDateTime.now().plusMinutes(30).atZone(ZoneId.systemDefault()).toInstant());

        return Jwts.builder().subject(username).expiration(date).signWith(privateKey, Jwts.SIG.RS256).compact();
    }
}
