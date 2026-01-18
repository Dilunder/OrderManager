package org.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.io.InputStream;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

@Configuration
public class KeyConfig {
    private static final String PRIVATEKEYPATH = "keys/private.pem";
    private static final String PUBLICKEYPATH = "keys/public.pem";

    private String readKeyFile(String path) {
        ClassPathResource resource = new ClassPathResource(path);
        try(InputStream inputStream = resource.getInputStream()){
            return new String(inputStream.readAllBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Bean
    public PrivateKey getPrivateKey() throws NoSuchAlgorithmException, InvalidKeySpecException {
        String keyContent = readKeyFile(PRIVATEKEYPATH);
        keyContent = keyContent.replace("-----BEGIN PRIVATE KEY-----", "");
        keyContent = keyContent.replace("-----END PRIVATE KEY-----", "");
        keyContent = keyContent.replaceAll("\\s+", "");
        byte[] decoded = Base64.getDecoder().decode(keyContent);
        PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(decoded);
        return KeyFactory.getInstance("RSA").generatePrivate(spec);
    }

    @Bean
    public PublicKey getPublicKey() throws NoSuchAlgorithmException, InvalidKeySpecException {
        String keyContent = readKeyFile(PUBLICKEYPATH);
        keyContent = keyContent.replace("-----BEGIN PUBLIC KEY-----", "");
        keyContent = keyContent.replace("-----END PUBLIC KEY-----", "");
        keyContent = keyContent.replaceAll("\\s+", "");
        byte[] decoded = Base64.getDecoder().decode(keyContent);
        X509EncodedKeySpec spec = new X509EncodedKeySpec(decoded);
        return KeyFactory.getInstance("RSA").generatePublic(spec);
    }
}
