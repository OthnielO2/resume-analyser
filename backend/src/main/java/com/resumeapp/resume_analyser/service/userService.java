package com.resumeapp.resume_analyser.service;

import com.resumeapp.resume_analyser.model1.user;
import com.resumeapp.resume_analyser.repository.userRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class userService {
    
    private final userRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    @Autowired
    public userService(userRepository userRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public user registerUser(String email, String password) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        String encodedPassword = passwordEncoder.encode(password);
        user user = new user(email, encodedPassword);
        return userRepository.save(user);
    }
}
