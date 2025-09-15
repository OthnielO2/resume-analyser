package com.resumeapp.resume_analyser.controller;

import com.resumeapp.resume_analyser.model1.user;
import com.resumeapp.resume_analyser.service.userService;
import com.resumeapp.resume_analyser.repository.userRepository;
import com.resumeapp.resume_analyser.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = {"http://localhost:5173", "http://127.0.0.1:5173"})
public class userController {

    private final userService userService;
    private final userRepository userRepository;
    private final JwtUtil jwtUtil;

    @Autowired
    public userController(userService userService, userRepository userRepository, JwtUtil jwtUtil) {
        this.userService = userService;
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
public user register(@RequestBody user user) {
    return userService.registerUser(user.getEmail(), user.getPassword());
    }

    @PostMapping("/login")
public String login(@RequestBody user user) {
    user existingUser = userRepository.findByEmail(user.getEmail())
            .orElseThrow(() -> new RuntimeException("Invalid email"));

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    if (!encoder.matches(user.getPassword(), existingUser.getPassword())) {
        throw new RuntimeException("Invalid password");
    }

    return jwtUtil.generateToken(existingUser.getEmail());
    }

    @RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello, you are authenticated!";
    }
    }



    
}
