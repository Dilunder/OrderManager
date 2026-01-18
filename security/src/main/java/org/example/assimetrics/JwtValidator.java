package org.example.assimetrics;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Service;

import java.security.PublicKey;

@Service
public class JwtValidator {
    private final PublicKey publicKey;

    public JwtValidator(PublicKey publicKey) {
        this.publicKey = publicKey;
    }

    public boolean validateJwtToken(String token){
        try {
            Jwts.parser().verifyWith(publicKey).build().parse(token);
            return true;
        } catch (JwtException je){
            System.out.println(je.getMessage());
        }
        return false;
    }
}
