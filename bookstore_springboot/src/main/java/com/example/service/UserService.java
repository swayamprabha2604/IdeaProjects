package com.example.service;

import com.example.entity.User;
import com.example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Use this method in BookController
    public User authenticate(String username, String password, String role) {
        return userRepository.findByUsernameAndPasswordAndRole(username, password, role);
    }

    // Optional utility
    public boolean validateUser(String username, String password, String role) {
        return authenticate(username, password, role) != null;
    }

    public User getUser(String username, String role) {
        return userRepository.findByUsernameAndRole(username, role);
    }
}
