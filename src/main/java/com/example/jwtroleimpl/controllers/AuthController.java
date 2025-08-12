package com.example.jwtroleimpl.controllers;


import com.example.jwtroleimpl.tokengen.JwtUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping(path = "/login")
    public String login(@RequestParam String username, @RequestParam String role) {
        System.out.println("hapa");
        // In a real app, validate user and role from DB
        if (!role.equals("APPLICANT") && !role.equals("OFFICER")) {
            throw new RuntimeException("Invalid role");
        }

        return jwtUtil.generateToken(username, role);
    }
}
