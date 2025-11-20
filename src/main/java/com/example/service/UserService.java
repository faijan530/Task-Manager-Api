package com.example.service;

import com.example.dto.RegisterRequest;
import com.example.model.User;
import com.example.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void register(RegisterRequest req) {
        String role = req.getRole() != null ? req.getRole() : "USER";

        if ("ADMIN".equalsIgnoreCase(role)) {
            boolean adminExists = userRepository.existsByRole("ADMIN");
            if (adminExists) {
                throw new RuntimeException("Already an admin exists. Only one admin allowed.");
            }
        }

        User user = new User();
        user.setUsername(req.getUsername());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(role);

        userRepository.save(user);
    }
}
