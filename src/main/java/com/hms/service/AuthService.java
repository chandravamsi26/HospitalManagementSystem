package com.hms.service;

import com.hms.entity.Role;
import com.hms.entity.User;
import com.hms.repository.UserRepository;
import com.hms.security.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthService {

    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(AuthenticationManager authManager, JwtUtil jwtUtil,
                       UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Map<String, String> login(String email, String password) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, password)
        );

        User user = userRepository.findByEmail(email).orElseThrow();
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());

        return Map.of("token", token, "role", user.getRole().name());
    }

    public Map<String, String> register(String email, String password, String roleStr) {
        if (userRepository.existsByEmail(email)) {
            return Map.of("message", "Email already registered");
        }

        Role role;
        try {
            role = Role.valueOf("ROLE_" + roleStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            return Map.of("message", "Invalid role. Use 'PATIENT' or 'DOCTOR'");
        }

        boolean enabled = role == Role.ROLE_PATIENT; // Patients auto-enabled, Doctors need approval

        User newUser = User.builder()
                .email(email)
                .password(passwordEncoder.encode(password))
                .role(role)
                .enabled(enabled)
                .build();

        userRepository.save(newUser);

        if (role == Role.ROLE_DOCTOR) {
            return Map.of("message", "Doctor registration pending admin approval");
        } else {
            return Map.of("message", "Patient registered successfully");
        }
    }
}
