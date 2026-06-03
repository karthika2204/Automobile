package com.example.automobile.controller;

import com.example.automobile.model.User;
import com.example.automobile.model.dto.LoginResponse;
import com.example.automobile.model.dto.RegisterResponse;
import com.example.automobile.repository.UserRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/") // Base path for the controller
public class UserController {

    @Autowired
    private UserRepository userRepository;


    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> registerUser(@Valid @NotNull @ModelAttribute User user, BindingResult bindingResult) { // Added @NotNull
        if (bindingResult.hasErrors()) {
            String errorMessage = bindingResult.getFieldErrors().stream().map(error ->
                    error.getDefaultMessage()).collect(Collectors.joining(","));
            return new ResponseEntity<>(new RegisterResponse(errorMessage, false), HttpStatus.BAD_REQUEST);
        }
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            return new ResponseEntity<>(new RegisterResponse("Username is already taken!", false), HttpStatus.BAD_REQUEST);
        }
        // Validate role


        user.setUsername(user.getUsername());
        user.setPassword(user.getPassword());
        user.setRole(user.getRole());
        userRepository.save(user);
        return new ResponseEntity<>(new RegisterResponse("User registered successfully!", true), HttpStatus.CREATED);
    }


    // This endpoint is typically handled by Spring Security's formLogin
    // but can be used to serve a custom login page or message.
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @NotNull @ModelAttribute User user, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            String errorMessage = bindingResult.getFieldErrors().stream().map(error ->
                    error.getDefaultMessage()).collect(Collectors.joining(","));
            return new ResponseEntity<>(new LoginResponse(errorMessage, false), HttpStatus.BAD_REQUEST);
        }

        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            if (userRepository.findByPassword(user.getPassword()).isPresent()) {
                return new ResponseEntity<>(new LoginResponse("Login successful", true), HttpStatus.OK);
            }
        }

        return new ResponseEntity<>(new LoginResponse("Login fails..please enter correct user name and password", false), HttpStatus.BAD_REQUEST);
    }


    @DeleteMapping("/users/{username}")
    @Transactional
    public ResponseEntity<RegisterResponse> deleteUser(@PathVariable String username) {
        if (!userRepository.findByUsername(username).isPresent()) {
            return new ResponseEntity<>(new RegisterResponse("User not found!", false), HttpStatus.NOT_FOUND);
        }
        userRepository.deleteByUsername(username);
        return new ResponseEntity<>(new RegisterResponse("User '" + username + "' deleted successfully!", true), HttpStatus.OK);
    }
}


