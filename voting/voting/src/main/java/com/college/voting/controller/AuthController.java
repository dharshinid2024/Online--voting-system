package com.college.voting.controller;

import com.college.voting.dto.LoginRequest;
import com.college.voting.dto.LoginResponse;
import com.college.voting.security.JwtUtil;
import com.college.voting.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    AuthService authService;

    @Autowired
    JwtUtil jwt;

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest loginRequest){

        return authService.login(loginRequest);
    }
    @GetMapping("/validate")
    public String validate(@RequestParam String token){
        return jwt.validateToken(token);
    }


}