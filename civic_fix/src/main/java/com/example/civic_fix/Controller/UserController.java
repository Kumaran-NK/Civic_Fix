package com.example.civic_fix.Controller;

import org.springframework.web.bind.annotation.*;

import com.example.civic_fix.Entity.User;
import com.example.civic_fix.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        return userService.registerUser(user);
    }

    @PostMapping("/login/email")
    public User loginByEmail(@RequestParam String email,
                             @RequestParam String password) {
        return userService.loginByEmail(email, password);
    }

    @PostMapping("/login/phone")
    public User loginByPhone(@RequestParam String phone,
                             @RequestParam String password) {
        return userService.loginByPhone(phone, password);
    }
    
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }
}
