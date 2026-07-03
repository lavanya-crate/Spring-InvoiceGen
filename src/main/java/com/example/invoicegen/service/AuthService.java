package com.example.invoicegen.service;

import com.example.invoicegen.model.AuthRequest;
import com.example.invoicegen.model.User;
import com.example.invoicegen.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
   private PasswordEncoder passwordEncoder;
   private UserRepository repository;
   private AuthenticationManager authentication;
   private JwtService jwtService;

    public AuthService(UserRepository repository,PasswordEncoder passwordEncoder,AuthenticationManager authentication,JwtService jwtService) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.authentication=authentication;
        this.jwtService= jwtService;
    }


    public User register(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return repository.save(user);
    }

    public String login(AuthRequest login) {
        try {
            authentication.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            login.getUsername(),
                            login.getPassword()
                    )
            );

            return jwtService.generateToken(login.getUsername());

        } catch (Exception e) {
            return "Invalid username or password";
        }
    }
}
