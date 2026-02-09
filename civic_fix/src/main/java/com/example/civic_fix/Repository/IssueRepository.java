package com.example.civic_fix.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.civic_fix.Entity.Issue;

@Repository
public interface IssueRepository extends JpaRepository<Issue, Long> {

    List<Issue> findByReportedBy_UserId(Long userId);

 
    List<Issue> findByAssignedDepartment_DepartmentId(Long departmentId);

    List<Issue> findByStatus(String status);
}
