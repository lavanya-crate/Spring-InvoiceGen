package com.example.invoicegen.controller;

import com.example.invoicegen.model.AuthRequest;
import com.example.invoicegen.model.User;
import com.example.invoicegen.service.AuthService;
import com.example.invoicegen.service.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private AuthService service;


    public AuthController(AuthService service) {
        this.service= service;

    }

    // REGISTER
    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user){
        return new ResponseEntity<>(service.register(user), HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody AuthRequest login){
        return new ResponseEntity<>(service.login(login), HttpStatus.OK);
    }

}