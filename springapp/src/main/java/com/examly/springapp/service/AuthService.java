package com.examly.springapp.service;

import com.examly.springapp.dto.AuthResponse;
import com.examly.springapp.dto.LoginRequest;
import com.examly.springapp.dto.RegisterRequest;
import com.examly.springapp.exception.DuplicateResourceException;
import com.examly.springapp.exception.RegistrationNotAllowedException;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Role;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    public AuthResponse register(RegisterRequest request) {

        // Block ADMIN from public registration — 403 Forbidden
        if (request.getRole() == Role.ADMIN) {
            throw new RegistrationNotAllowedException("Admin registration is not allowed through public API");
        }

        // Block SPEAKER, MODERATOR, SPONSOR — 403 Forbidden
        if (request.getRole() == Role.SPEAKER
                || request.getRole() == Role.MODERATOR
                || request.getRole() == Role.SPONSOR) {
            throw new RegistrationNotAllowedException(
                    "Role " + request.getRole() + " cannot be self-registered. Contact your Organizer or Admin.");
        }

        // Duplicate email check — 409 Conflict
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already exists");
        }

        // Default to ATTENDEE if no role provided
        Role assignedRole = (request.getRole() == null) ? Role.ATTENDEE : request.getRole();

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(assignedRole);

        userRepository.save(user);

        String token = jwtUtil.generateToken(user.getEmail());

        return new AuthResponse(token, "Registration Successful", assignedRole);
    }

    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword())
        );

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        String token = jwtUtil.generateToken(user.getEmail());

        return new AuthResponse(token, "Login Successful", user.getRole());
    }
}
