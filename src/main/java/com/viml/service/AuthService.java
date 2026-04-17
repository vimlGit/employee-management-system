package com.viml.service;

import com.viml.dto.AuthResponse;
import com.viml.dto.LoginRequest;
import com.viml.dto.RegisterRequest;
import com.viml.entity.User;
import com.viml.repository.UserRepository;
import com.viml.utility.JwtUtil;
import com.viml.utility.Role;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public String register(RegisterRequest request) {

        // check existing user
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());

        // 🔐 hash password
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole(Role.USER); // default role

        userRepository.save(user);

        return "User registered successfully";
    }

    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String token =  jwtUtil.generateToken(user.getEmail());

        return new AuthResponse(token, "Login successful");
    }
}
