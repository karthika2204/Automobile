package com.example.automobile.controller;

import com.example.automobile.model.User;
import com.example.automobile.model.dto.LoginResponse;
import com.example.automobile.model.dto.RegisterResponse;
import com.example.automobile.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/") // Base path for the controller
public class UserController {

    @Autowired
    private UserRepository userRepository;


    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> registerUser(@RequestBody User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            return new ResponseEntity<>(new RegisterResponse("Username already exists", false), HttpStatus.BAD_REQUEST);
        }
        user.setUsername(user.getUsername());
        user.setPassword(user.getPassword());
        userRepository.save(user);
        return new ResponseEntity<>(new RegisterResponse("User registered successfully", true), HttpStatus.CREATED);
    }

    // This endpoint is typically handled by Spring Security's formLogin
    // but can be used to serve a custom login page or message.
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            if (userRepository.findByPassword(user.getPassword()).isPresent()) {
                return new ResponseEntity<>(new LoginResponse("Login successful", true), HttpStatus.CREATED);
            }
        }
        return new ResponseEntity<>(new LoginResponse("Login fails..please enter correct user name and password", false), HttpStatus.BAD_REQUEST);
    }


}
