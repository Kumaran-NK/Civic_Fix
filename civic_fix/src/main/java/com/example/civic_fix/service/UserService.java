package com.example.civic_fix.service;
import com.example.civic_fix.Entity.User;

public interface UserService {
    User registerUser(User user);

    User loginByEmail(String email, String password);

    User loginByPhone(String phone, String password);

    User getUserById(Long userId);
}
