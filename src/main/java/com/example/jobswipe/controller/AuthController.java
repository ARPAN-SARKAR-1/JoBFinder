package com.example.jobswipe.controller;

import com.example.jobswipe.model.User;
import com.example.jobswipe.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<User> signup(@RequestBody User user) {
        return ResponseEntity.ok(userService.registerUser(user));
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user) {
        // Simple login check (in real app, use JWT/Spring Security)
        return userService.findByEmail(user.getEmail())
                .filter(u -> u.getPassword().equals(user.getPassword()))
                .map(u -> ResponseEntity.ok("LOGIN_SUCCESS"))
                .orElse(ResponseEntity.status(401).body("INVALID_CREDENTIALS"));
    }
}
