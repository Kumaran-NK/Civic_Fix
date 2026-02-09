package com.example.civic_fix.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.civic_fix.Entity.User;
import com.example.civic_fix.Repository.UserRepository;

@Service
public class UserServiceImpl implements  UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    @Override
    public User registerUser(User user){
        if(userRepository.existsByEmail(user.getEmail())){
            throw new RuntimeException("Email already Registered !");
        }

        if(userRepository.existsByPhone(user.getPhone())){
            throw new RuntimeException("Email already Registered !");          
        }

        String hashedPassword = passwordEncoder.encode(user.getPasswordHash());
        user.setPasswordHash(hashedPassword);

        return userRepository.save(user);
    }

    @Override
    public User loginByEmail(String email, String password){

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(password, user.getPasswordHash())) {
            throw new RuntimeException("Invalid email or password");
        }

        return user;
    }

    @Override
    public User loginByPhone(String phone, String password){
        User user = userRepository.findByPhone(phone)
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(password, user.getPasswordHash())) {
            throw new RuntimeException("Invalid email or password");
        }

        return user;
    }

    @Override
    public User getUserById(Long userId){
        return userRepository.findByUserId(userId).orElseThrow(() -> new RuntimeException("User not found"));
    }
}
