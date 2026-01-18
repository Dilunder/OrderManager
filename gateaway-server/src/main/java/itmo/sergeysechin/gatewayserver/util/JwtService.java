package itmo.sergeysechin.gatewayserver.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import org.springframework.core.io.Resource;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.stream.Collectors;

@Service
public class JwtService {
    /*
    @Value("${jwt.secret}")
    private String jwtSecret;

    public SecretKey getSignKey(){
        byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public void validateToken(String jwtToken){
        Jwts.parserBuilder().setSigningKey(getSignKey()).build().parseClaimsJws(jwtToken);
    }
    */
    @Value("${jwt.public-key-location}")
    private Resource publicKeyResource;

    private volatile PublicKey cachedPublicKey;

    private PublicKey getPublicKey() {
        if (cachedPublicKey != null) return cachedPublicKey;
        synchronized (this) {
            if (cachedPublicKey != null) return cachedPublicKey;
            try (var is = publicKeyResource.getInputStream();
                 var br = new BufferedReader(new InputStreamReader(is))) {

                String pem = br.lines().collect(Collectors.joining("\n"))
                        .replace("-----BEGIN PUBLIC KEY-----", "")
                        .replace("-----END PUBLIC KEY-----", "")
                        .replaceAll("\\s+", "");

                byte[] decoded = Base64.getDecoder().decode(pem);
                X509EncodedKeySpec spec = new X509EncodedKeySpec(decoded);
                cachedPublicKey = KeyFactory.getInstance("RSA").generatePublic(spec);
                return cachedPublicKey;
            } catch (Exception e) {
                throw new IllegalStateException("Failed to load public key", e);
            }
        }
    }

    public Claims validateAndGetClaims(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(getPublicKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (JwtException e) {
            throw new IllegalArgumentException("Invalid JWT", e);
        }
    }
}
