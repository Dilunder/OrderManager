package org.example.controller;

import org.example.dto.AuthRequest;
import org.example.model.User;
import org.example.service.UserService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class UserController {
    private final UserService userService;
    private final AuthenticationManager authenticationManager;

    public UserController(UserService userService, AuthenticationManager authenticationManager) {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
    }


    @PostMapping("/createUser")
    public String addUser(@RequestBody User user){
        return userService.saveUser(user);
    }

    @PostMapping("/token")
    public String getToken(@RequestBody AuthRequest userDto){
        System.out.println(userService.generateToken(userDto.name()));
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(userDto.name(), userDto.password()));

        if (authentication.isAuthenticated()) {
            return userService.generateToken(userDto.name());
        } else {
            throw new RuntimeException("неверные учетные данные");
        }
    }

    @GetMapping("/validToken")
    public boolean validateToken(@RequestParam String token){
        return userService.validateToken(token);
    }
}
