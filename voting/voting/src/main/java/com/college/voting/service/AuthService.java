package com.college.voting.service;

import com.college.voting.dto.LoginRequest;
import com.college.voting.dto.LoginResponse;
import com.college.voting.model.Student;
import com.college.voting.repository.StudentRepository;
import com.college.voting.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    StudentRepository repo;

    @Autowired
    JwtUtil jwt;

    public LoginResponse login(
            LoginRequest loginRequest) {

        Student student =
                repo.findByEmail(
                        loginRequest.getEmail());

        if (student == null) {

            throw new RuntimeException(
                    "Invalid Email");
        }

        if (!student.getPassword()
                .equals(loginRequest.getPassword())) {

            throw new RuntimeException(
                    "Invalid Password");
        }

        String token =
                jwt.generateToken(
                        student.getEmail());

        return new LoginResponse(
                token,
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.isVoted()
        );
    }
}