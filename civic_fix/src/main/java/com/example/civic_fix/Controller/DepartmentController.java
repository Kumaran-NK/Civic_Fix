    package com.example.civic_fix.Controller;

    import org.springframework.web.bind.annotation.RequestMapping;
    import org.springframework.web.bind.annotation.RestController;

    import com.example.civic_fix.Entity.Department;
    import com.example.civic_fix.service.DepartmentService;
    import org.springframework.web.bind.annotation.PostMapping;
    import org.springframework.web.bind.annotation.RequestBody;

    import java.util.List;

    import org.springframework.web.bind.annotation.GetMapping;
    import org.springframework.web.bind.annotation.PathVariable;




    @RestController
    @RequestMapping("/api/departments")
    public class DepartmentController { 
        private final DepartmentService departmentService;

        public DepartmentController(DepartmentService departmentService){
            this.departmentService = departmentService;
        }

        @PostMapping
        public Department createDepartment(@RequestBody Department department){
            return departmentService.createDepartment(department);
        }

        @GetMapping
        public List<Department> getAllDepartments(){
            return departmentService.getAllDepartments();
        }

        @GetMapping("/{id}")
        public Department getDepartmentById(@PathVariable Long departmentId){
            return departmentService.getDepartmentById(departmentId);
        }

    }
