package com.example.dao;

import com.example.model.User;
import java.util.List;

public interface UserDAO {
    boolean register(User user);
    User login(String username, String password);
    boolean updatePassword(String username, String newPassword);
    boolean deleteUser(String username);
    List<User> getAllUsers();
}
