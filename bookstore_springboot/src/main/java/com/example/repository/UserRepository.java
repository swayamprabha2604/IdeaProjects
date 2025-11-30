package com.example.repository;

import com.example.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsernameAndPasswordAndRole(String username, String password, String role);
    User findByUsernameAndRole(String username, String role);
}
