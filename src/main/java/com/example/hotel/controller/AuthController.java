package com.example.hotel.controller;

import com.example.hotel.security.JwtUtil;
import com.example.hotel.security.LoginRequest;
import com.example.hotel.security.LoginResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

// Handles login: check credentials and returns and returns jwt
@RestController
public class AuthController {
    // Check pw & username against our users
    private final AuthenticationManager authenticationManager;
    // Creates the token
    private final JwtUtil jwtUtil;
    // spring inject
    public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    // POST /login: verify cred and return a token
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        // throws error if pw or un is wrong
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password()));

        // get role name
        String role = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElse("ROLE_USER")
                .replace("ROLE_", "");

        // Create token and send back
        String token = jwtUtil.generateToken(authentication.getName(), role);
        return ResponseEntity.ok(new LoginResponse(token));
    }
}
