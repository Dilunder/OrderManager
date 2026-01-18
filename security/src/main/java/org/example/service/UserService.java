package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.assimetrics.JwtGenerator;
import org.example.assimetrics.JwtValidator;
import org.example.model.User;
import org.example.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtValidator jwtValidator;
    private final JwtGenerator jwtGenerator;

    public String saveUser(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return user.toString();
    }

    public String generateToken(String username){
        return jwtGenerator.generateJwtToken(username);
    }

    public boolean validateToken(String token){
        return jwtValidator.validateJwtToken(token);
    }
}
