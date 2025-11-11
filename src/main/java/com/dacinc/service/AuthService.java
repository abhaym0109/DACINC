package com.dacinc.service;

import com.dacinc.dto.AuthRequestDTO;
import com.dacinc.dto.AuthResponseDTO;
import com.dacinc.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AuthService implements UserDetailsService {
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired
    @Lazy
    private AuthenticationManager authenticationManager;
    
    // Simple in-memory user for demo purposes
    // In production, this should be loaded from database
    private static final String DEMO_USERNAME = "admin";
    private static final String DEMO_PASSWORD = "admin123";
    
    public AuthResponseDTO authenticate(AuthRequestDTO authRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authRequest.getUsername(),
                        authRequest.getPassword()
                )
        );
        
        String token = jwtUtil.generateToken(authRequest.getUsername());
        return new AuthResponseDTO(token);
    }
    
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if (DEMO_USERNAME.equals(username)) {
            return org.springframework.security.core.userdetails.User.builder()
                    .username(DEMO_USERNAME)
                    .password("{noop}" + DEMO_PASSWORD) // {noop} for plain text password (demo only)
                    .roles("USER")
                    .build();
        }
        throw new UsernameNotFoundException("User not found: " + username);
    }
}

