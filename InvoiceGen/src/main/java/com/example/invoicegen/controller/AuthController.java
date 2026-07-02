package com.example.invoicegen.controller;

import com.example.invoicegen.model.AuthRequest;
import com.example.invoicegen.model.User;
import com.example.invoicegen.repository.UserRepository;
import com.example.invoicegen.service.JwtService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final JwtService jwtService;

    public AuthController(UserRepository userRepository, JwtService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    // REGISTER
    @PostMapping("/register")
    public User register(@RequestBody User user) {

        User existingUser =
                userRepository.findByUsername(user.getUsername());

        if (existingUser != null) {
            throw new RuntimeException("Username already exists");
        }

        return userRepository.save(user);
    }

    // LOGIN
    @PostMapping("/login")
    public String login(@RequestBody AuthRequest request) {

        System.out.println("Input Username: " + request.getUsername());
        System.out.println("Input Password: " + request.getPassword());

        User user = userRepository.findByUsername(request.getUsername());

        System.out.println("DB User: " + user);

        if (user != null &&
                user.getPassword().equals(request.getPassword())) {
            return jwtService.generateToken(user.getUsername());
        }

        return "Invalid Credentials";
    }
}