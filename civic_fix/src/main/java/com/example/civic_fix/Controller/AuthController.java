package com.example.civic_fix.Controller;

import org.springframework.web.bind.annotation.*;

import com.example.civic_fix.Entity.*;
import com.example.civic_fix.Repository.DepartmentRepository;
import com.example.civic_fix.dto.*;
import com.example.civic_fix.security.JwtUtil;
import com.example.civic_fix.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final DepartmentRepository departmentRepository;

    public AuthController(
            UserService userService,
            JwtUtil jwtUtil,
            DepartmentRepository departmentRepository) {

        this.userService = userService;
        this.jwtUtil = jwtUtil;
        this.departmentRepository = departmentRepository;
    }

    @PostMapping("/register") 
    public String register(@RequestBody RegisterRequest request) {

        Department department = null;
        if (request.getDepartmentId() != null) {
            department = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new RuntimeException("Department not found"));
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setPasswordHash(request.getPassword()); 
        user.setRole(Role.valueOf(request.getRole()));
        user.setDepartment(department);

        User savedUser = userService.registerUser(user);

        String token = jwtUtil.generateToken(
                savedUser.getUserId(),
                savedUser.getRole().name()
        );

        return new AuthResponse(token) + "User Registered Successfully";
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {

        User user = userService.loginByEmail(
                request.getEmail(),
                request.getPassword()
        );

        String token = jwtUtil.generateToken(
                user.getUserId(),
                user.getRole().name()
        );

        return new AuthResponse(token);
    }
}
