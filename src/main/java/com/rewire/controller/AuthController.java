package com.rewire.controller;

import com.rewire.model.User;
import com.rewire.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<User> signup(@RequestBody User user) {
        User savedUser = userService.register(user);
        return ResponseEntity.ok(savedUser);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user) {
        Optional<User> loggedIn = userService.login(user.getEmail(), user.getPassword());
        return loggedIn.isPresent()
                ? ResponseEntity.ok("Login successful! Welcome " + loggedIn.get().getName())
                : ResponseEntity.status(401).body("Invalid credentials");
    }
    
    @GetMapping("/hello")
    public String hello() {
        return "Rewire backend is working!";
    }

}
