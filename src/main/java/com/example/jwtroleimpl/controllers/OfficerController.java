package com.example.jwtroleimpl.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/officer")
public class OfficerController {
    @GetMapping("/dashboard")
    public String dashboard() {
        return "Welcome Officer!";
    }
}
