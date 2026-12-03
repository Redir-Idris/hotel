package com.example.hotel.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

// Runs once for every request: reads the JWT from the Authorization header and logs the user in
@Component
public class JwtFilter extends OncePerRequestFilter {
    // prefix comes before token in header
    private static final String BEARER_PREFIX = "Bearer ";

    // validate token and read content
    private final JwtUtil jwtUtil;

    // spring injects jwUtils
    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        // Read auth header from request
        String header = request.getHeader("Authorization");

        // only if header exists and start with bearer
        if (header != null && header.startsWith(BEARER_PREFIX)) {

            // cut Bearer so only token itself remains
            String token = header.substring(BEARER_PREFIX.length());

            // login user if token real and not expired
            if (jwtUtil.isTokenValid(token)){
                String username = jwtUtil.extractUsername(token);
                String role = jwtUtil.extractRole(token);

                // spring security login object: roles
                UsernamePasswordAuthenticationToken authenticationToken =
                        new UsernamePasswordAuthenticationToken(
                                username,
                                null,
                                List.of(new SimpleGrantedAuthority("ROLE_" + role)));

                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            }
        }
        // pass request to next filter
        filterChain.doFilter(request, response);
    }
}
