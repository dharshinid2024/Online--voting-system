package com.college.voting.controller;

import com.college.voting.dto.AdminLoginRequest;
import com.college.voting.model.Admin;
import com.college.voting.repository.AdminRepository;
import com.college.voting.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private AdminRepository adminRepository;

    @PostMapping("/add")
    public Admin addAdmin(@RequestBody Admin admin) {
        return adminRepository.save(admin);
    }

    @PostMapping("/login")
    public String login(@RequestBody AdminLoginRequest request) {
        return adminService.login(request);
    }
}