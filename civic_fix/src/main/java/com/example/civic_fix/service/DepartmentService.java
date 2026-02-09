package com.example.civic_fix.service;

import java.util.List;

import com.example.civic_fix.Entity.Department;

public interface  DepartmentService {
    Department createDepartment(Department department);

    List<Department> getAllDepartments();

    Department getDepartmentById(Long departmentId);
    
}
