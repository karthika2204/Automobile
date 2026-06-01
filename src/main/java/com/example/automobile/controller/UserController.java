package com.example.automobile.controller;

import com.example.automobile.model.User;
import com.example.automobile.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.security.Principal; // To get the authenticated user's name

@RestController
@RequestMapping("/") // Base path for the controller
public class UserController {

    @Autowired
    private UserRepository userRepository;



    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            return new ResponseEntity<>("Username is already taken!", HttpStatus.BAD_REQUEST);
        }
        user.setUsername(user.getUsername());
        user.setPassword(user.getPassword());
        userRepository.save(user);
        return new ResponseEntity<>("User registered successfully!", HttpStatus.CREATED);
    }

    // This endpoint is typically handled by Spring Security's formLogin
    // but can be used to serve a custom login page or message.
    @GetMapping("/login")
    public String login() {
        return "Please log in using your credentials. (This is a placeholder for a login page)";
    }

    @GetMapping("/dashboard")
    public String dashboard(Principal principal) {
        // 'Principal' object contains the authenticated user's information
        return "Welcome to the dashboard, " + principal.getName() + "! You are authenticated.";
    }

    @GetMapping("/public")
    public String publicPage() {
        return "This is a public page, accessible to everyone.";
    }
}
