package com.example.loginsystem.controller;

import com.example.loginsystem.common.Result;
import com.example.loginsystem.dto.AuthRequest;
import com.example.loginsystem.entity.User;
import com.example.loginsystem.repository.UserRepository;
import com.example.loginsystem.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin // Basic CORS for development
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public Result<String> login(@RequestBody AuthRequest authRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
        );
        if (authentication.isAuthenticated()) {
            return Result.success(jwtService.generateToken((org.springframework.security.core.userdetails.UserDetails)authentication.getPrincipal()));
        } else {
            return Result.error(401, "Invalid User Request");
        }
    }

    @PostMapping("/register")
    public Result<String> register(@RequestBody AuthRequest authRequest) {
        if(userRepository.findByUsername(authRequest.getUsername()).isPresent()) {
            return Result.error(400, "Username already exists");
        }
        User newUser = new User();
        newUser.setUsername(authRequest.getUsername());
        newUser.setPassword(passwordEncoder.encode(authRequest.getPassword()));
        newUser.setRole("ROLE_USER");
        userRepository.save(newUser);
        return Result.success("User Registered Successfully");
    }
}
