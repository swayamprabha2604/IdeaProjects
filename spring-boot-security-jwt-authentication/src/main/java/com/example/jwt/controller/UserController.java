package com.example.jwt.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    // ✅ Accessible to everyone (public endpoint)
    @GetMapping("/hello")
    public String hello() {
        return "Hello, this is a public endpoint!";
    }

    // ✅ Only users with ROLE_USER or ROLE_ADMIN
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    @GetMapping("/user")
    public String userAccess() {
        return "Hello USER - You are authenticated!";
    }

    // ✅ Only users with ROLE_ADMIN
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String adminAccess() {
        return "Hello ADMIN - You have admin privileges!";
    }
}
