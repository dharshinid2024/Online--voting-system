package com.college.voting.service;

import com.college.voting.dto.AdminLoginRequest;
import com.college.voting.model.Admin;
import com.college.voting.repository.AdminRepository;
import com.college.voting.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private JwtUtil jwtUtil;

    public String login(AdminLoginRequest request) {

        Admin admin = adminRepository.findByUsername(request.getUsername());

        if (admin == null) {
            return "Invalid Username";
        }

        if (admin.getPassword().equals(request.getPassword())) {
            return jwtUtil.generateToken(admin.getUsername());
        }

        return "Invalid Password";
    }
}