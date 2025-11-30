package com.example.service;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    // Sample method to simulate user handling
    public String getWelcomeMessage(String username) {
        return "Welcome, " + username + "!";
    }
}
