package com.example.civic_fix.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.civic_fix.Entity.Department;
import com.example.civic_fix.Repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService{
    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository){
        this.departmentRepository = departmentRepository;
    }


    @Override
    public Department createDepartment(Department department) {

        if (departmentRepository.existsByDepartmentName(department.getDepartmentName())) {
            throw new RuntimeException("Department already exists");
        }

        return departmentRepository.save(department);
    }

    @Override
    public List<Department> getAllDepartments(){
        return departmentRepository.findAll();
    }

    @Override
    public Department getDepartmentById(Long departmentId){
        return departmentRepository.findById(departmentId).orElseThrow(() -> new RuntimeException("Department Not found"));
    } 
}
